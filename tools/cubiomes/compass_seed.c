#include "finders.h"
#include "util.h"
#include <string.h>

#if defined(_WIN32)
#define EXPORT __declspec(dllexport)
#else
#define EXPORT __attribute__((visibility("default")))
#endif

static const struct {const char *name; int type;} structures[] = {
    {"village",Village},{"ancient_city",Ancient_City},{"mansion",Mansion},{"monument",Monument},
    {"pillager_outpost",Outpost},{"desert_pyramid",Desert_Pyramid},{"jungle_pyramid",Jungle_Pyramid},
    {"swamp_hut",Swamp_Hut},{"igloo",Igloo},{"shipwreck",Shipwreck},{"ocean_ruin",Ocean_Ruin},
    {"buried_treasure",Treasure},{"mineshaft",Mineshaft},{"ruined_portal",Ruined_Portal},
    {"trail_ruins",Trail_Ruins},{"trial_chambers",Trial_Chambers},{"fortress",Fortress},
    {"bastion_remnant",Bastion},{"end_city",End_City}
};

static int floor_div(int n,int d) {return n/d-(n%d<0);}
static int64_t distance2(int x,int z,Pos p) {
    int64_t dx=(int64_t)p.x-x, dz=(int64_t)p.z-z;
    return dx*dx+dz*dz;
}

/* Return 1 for a hit, 0 for no hit, -1 for an unsupported target, -2 for the wrong dimension. */
static int nearest_structure(Generator *g,const char *name,int x,int z,int radius,int *out) {
    int64_t limit=(int64_t)radius*radius+1, best=limit;
    if (!strcmp(name,"stronghold")) {
        if (g->dim!=DIM_OVERWORLD) return -2;
        StrongholdIter it;
        initFirstStronghold(&it,g->mc,g->seed);
        int remaining;
        do {
            /* In both supported versions skipping a distant biome check preserves the RNG sequence. */
            int margin=radius+224;
            int nearby=distance2(x,z,it.nextapprox)<=(int64_t)margin*margin;
            remaining=nextStronghold(&it,nearby ? g : NULL);
            int64_t d=distance2(x,z,it.pos);
            if (nearby && d<best) {best=d; out[0]=it.pos.x; out[1]=it.pos.z;}
        } while (remaining>0);
        return best<limit;
    }
    int type=-1;
    for (size_t i=0;i<sizeof(structures)/sizeof(structures[0]);i++)
        if (!strcmp(name,structures[i].name)) {type=structures[i].type; break;}
    if (type==Ruined_Portal && g->dim==DIM_NETHER) type=Ruined_Portal_N;
    StructureConfig cfg;
    if (type<0 || !getStructureConfig(type,g->mc,&cfg) || cfg.regionSize<=0) return -1;
    if (cfg.dim!=g->dim) return -2;
    int step=cfg.regionSize*16;
    SurfaceNoise surface;
    if (type==End_City) initSurfaceNoise(&surface,DIM_END,g->seed);
    for (int rz=floor_div(z-radius,step);rz<=floor_div(z+radius,step);rz++) {
        for (int rx=floor_div(x-radius,step);rx<=floor_div(x+radius,step);rx++) {
            Pos p;
            if (!getStructurePos(type,g->mc,g->seed,rx,rz,&p)) continue;
            int64_t d=distance2(x,z,p);
            if (d>=best || !isViableStructurePos(type,g,p.x,p.z,0)) continue;
            if (!isViableStructureTerrain(type,g,p.x,p.z)) continue;
            if (type==End_City && !isViableEndCityTerrain(g,&surface,p.x,p.z)) continue;
            best=d;out[0]=p.x;out[1]=p.z;
        }
    }
    return best<limit;
}

EXPORT const char *compass_biome_name(int version,int id) {
    return biome2str(version==1201 ? MC_1_20 : MC_1_21_1,id);
}

EXPORT int compass_seed_query(int version,int64_t seed,int dim,int large,const char *kind,
        const char *target,int x,int y,int z,int radius,int *out) {
    if ((version!=1201 && version!=1211) || dim < -1 || dim>1 || radius<1 || radius>8192) return -1;
    if (!strcmp(kind,"slime")) {
        if (dim!=DIM_OVERWORLD) return -2;
        out[0]=floor_div(x,16);out[1]=floor_div(z,16);
        return isSlimeChunk(seed,out[0],out[1]) ? 1 : 0;
    }
    Generator g;
    setupGenerator(&g,version==1201 ? MC_1_20 : MC_1_21_1,large ? LARGE_BIOMES : 0);
    applySeed(&g,dim,(uint64_t)seed);
    if (!strcmp(kind,"structure")) return nearest_structure(&g,target,x,z,radius,out);
    if (!strcmp(kind,"spawn")) {
        if (dim!=DIM_OVERWORLD) return -2;
        Pos p=estimateSpawn(&g,NULL);out[0]=p.x;out[1]=p.z;return 1;
    }
    if (!strcmp(kind,"biome_at")) {
        out[0]=getBiomeAt(&g,1,x,y,z);return out[0]>=0 ? 1 : -1;
    }
    if (strcmp(kind,"biome") || radius>4096) return -1;
    int id=-1;
    for (int i=0;i<256;i++) {
        const char *name=biome2str(g.mc,i);
        if (name && !strcmp(name,target) && biomeExists(g.mc,i)) {id=i;break;}
    }
    if (id<0) return -1;
    if (getDimension(id)!=dim) return -2;
    int best=radius*radius+1, found=0, extent=radius/64*64;
    for (int dz=-extent;dz<=extent;dz+=64) {
        for (int dx=-extent;dx<=extent;dx+=64) {
            int d=dx*dx+dz*dz;
            if (d<best && getBiomeAt(&g,1,x+dx,y,z+dz)==id) {
                best=d;out[0]=x+dx;out[1]=z+dz;found=1;
            }
        }
    }
    return found;
}
