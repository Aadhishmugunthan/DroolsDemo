package com.example.drools;

import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.stereotype.Component;
@Component
public class RulesService {

    private KieSession kieSession;

    public void initializeRules() {
        System.out.println("🔥 Initializing Drools...");

        KieServices ks = KieServices.Factory.get();
        KieContainer kContainer = ks.getKieClasspathContainer();

        System.out.println("📦 KieContainer = " + kContainer);

        this.kieSession = kContainer.newKieSession("myKieSession");

        System.out.println("✅ KieSession created = " + kieSession);
    }

    public int fireRules(Item item) {
        System.out.println("➡️ fireRules() called");

        if (kieSession == null) {
            throw new IllegalStateException("❌ KieSession is NULL");
        }

        kieSession.insert(item);
        int fired = kieSession.fireAllRules();

        System.out.println("🔥 Rules fired = " + fired);
        return fired;
    }
}
