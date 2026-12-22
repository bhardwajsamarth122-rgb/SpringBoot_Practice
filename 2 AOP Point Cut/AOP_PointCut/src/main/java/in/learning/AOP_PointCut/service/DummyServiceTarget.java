package in.learning.AOP_PointCut.service;

import org.springframework.stereotype.Service;

@Service
public class DummyServiceTarget {
    public void dummy() {
        System.out.println("dummy with target is called");
    }
}
