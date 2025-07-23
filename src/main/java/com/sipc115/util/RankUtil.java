package com.sipc115.util;

import com.sipc115.pojo.User;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RankUtil {
    /*
    *
    * */
    public static <listyh> List setRankList(List<User> userRankList){
        System.out.println("查表返回排名list:"+userRankList.toString());
        List list = new ArrayList<listyh>();
        for (int i=0;i<userRankList.size();i++){
            List listyh = new ArrayList<>(200);
            listyh.add(0,"name");
            listyh.add(1,"updateTime");
            listyh.add(2,"totalBadges");
            listyh.set(0,userRankList.get(i).getName());
            listyh.set(1,userRankList.get(i).getUpdateTime());
            listyh.set(2,userRankList.get(i).getTotalBadges());
            list.add(listyh);
        }

        return list;
    }
}
