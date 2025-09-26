package FirstProject.example.FirstProject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Car {

    @Autowired
    private Wheel wheel;
    @Autowired
    private Color color;
    @Autowired
    private Engine engine;
    
    @GetMapping("/ok")
    public String ok(){
        return wheel.move();
    }
    @GetMapping("/color")
    public String color(){
        return color.red();
    }

    @GetMapping("/engine")
    public String engine(){
        return engine.running();
    }

}
