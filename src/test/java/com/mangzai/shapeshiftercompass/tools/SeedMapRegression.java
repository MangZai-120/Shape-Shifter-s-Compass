package com.mangzai.shapeshiftercompass.tools;

import com.mangzai.shapeshiftercompass.ai.LocalActionRouter;
import com.sun.jna.Platform;
import java.util.Arrays;
import java.util.Random;

final class SeedMapRegression {
    private static void require(boolean condition,String message) {
        if (!condition) throw new AssertionError(message);
    }
    static void run() throws Exception {
        var near=LocalActionRouter.parse("最近的村庄在哪？");
        require(near!=null && near.tool().equals("query_seed_map") && near.args().get("type").getAsString().equals("structure"),"local seed-map question");
        require(LocalActionRouter.parse("最近的玩家在哪？")==null,"do not intercept other questions");
        for (String question:new String[]{"最近的村庄在哪？只给坐标","只给坐标：最近的村庄在哪？","种子地图 结构 村庄，只给坐标"})
            require(LocalActionRouter.parse(question).args().get("coordinates_only").getAsBoolean(),"explicit short-form seed request");
        require(LocalActionRouter.parse("只给坐标，给魔法书加10点经验")==null,"style suffix cannot enable a mutation");
        require(SeedMapTool.locationReply("村庄",58,-58,-272,160,null,false).equals(
                "按种子推算，村庄在你西南边，离你大约 396 格。坐标是 X=-272，Z=160。"),"navigation is grounded in seed, direction and distance");
        require(SeedMapTool.locationReply("村庄",58,-58,-272,160,null,true).equals("X=-272，Z=160"),"coordinate-only response");
        require(SeedMapTool.locationReply("樱花树林",58,-58,58,262,96,true).equals("X=58，Y=96，Z=262"),"biome height retained");
        require(SeedMapTool.locationReply("世界出生点",0,0,0,0,null,false).contains("就在你现在的位置"),"no invented direction at origin");
        require(LocalActionRouter.parse("种子地图 群系 樱花树林 4096 96").args().get("y").getAsInt()==96,"biome altitude");
        var cls=SeedMapTool.class;
        String prefix="/cubiomes/"+Platform.RESOURCE_PREFIX+"/";
        if (cls.getResource(prefix+System.mapLibraryName("ssc_compass_cubiomes"))==null) return;
        var loader=cls.getDeclaredMethod("library");loader.setAccessible(true);
        var api=(SeedMapTool.Bindings)loader.invoke(null);
        int[] pos=new int[2];
        for (int version : new int[]{1201,1211}) {
            int hit=api.compass_seed_query(version,123456789L,0,0,"structure","village",58,66,-58,4096,pos);
            require(hit==1 && Arrays.equals(pos,new int[]{-272,160}),"village regression "+version);
            require(api.compass_seed_query(version,123456789L,0,0,"biome_at","",58,66,-58,1,pos)==1
                    && "beach".equals(api.compass_biome_name(version,pos[0])),"biome at a block");
            require(api.compass_seed_query(version,1L,-1,0,"structure","village",0,64,0,512,pos)==-2,"dimension validation");
            for (long seed : new long[]{0,-1,Long.MIN_VALUE,Long.MAX_VALUE}) {
                int cx=-2,cz=3;
                long salt=seed+(long)(cx*cx*4987142)+(long)(cx*5947611)+(long)(cz*cz)*4392871L+(long)(cz*389711);
                boolean expected=new Random(salt^987234911L).nextInt(10)==0;
                int result=api.compass_seed_query(version,seed,0,0,"slime","",-17,64,48,1,pos);
                require(Arrays.equals(pos,new int[]{cx,cz}) && (result==1)==expected,"negative chunk flooring / 64-bit seed");
            }
        }
        require(api.compass_seed_query(1201,123456789L,0,0,"structure","trial_chambers",0,64,0,4096,pos)==-1,"trial chamber version gate");
        require(api.compass_seed_query(1211,123456789L,0,0,"structure","trial_chambers",0,64,0,4096,pos)==1,"1.21 trial chamber");
        System.out.println("Compass native seed map regression PASS on "+Platform.RESOURCE_PREFIX);
    }
}
