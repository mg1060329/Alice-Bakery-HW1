package com.homework.Bakery.baker;

import com.homework.Bakery.frosting.Frosting;
import com.homework.Bakery.syrup.Syrup;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CakeBaker {

//    private final Frosting frosting;
//    private final Syrup syrup;
//
//    public CakeBaker(Frosting frosting, Syrup syrup) {
//        this.frosting = frosting;
//        this.syrup = syrup;
//    }

    private final List<Frosting> frostings;
    private final List<Syrup> syrups;

    public CakeBaker(List<Frosting> frostings, List<Syrup> syrups) {
        this.frostings = frostings;
        this.syrups = syrups;
    }


//    public void bakeCake(){
//        System.out.println("Baking a cake with "+ frosting.getFrostingType()
//        + " and " + syrup.getSyrupType());
//    }

    public void bakeCake() {
        for (Frosting f : frostings) {
            for (Syrup s : syrups) {
                System.out.println("Baking cake with " + f.getFrostingType() + "  and " + s.getSyrupType() );
            }
        }
    }

}
