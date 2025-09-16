package com.tarini.sep9monolith;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.data.mongodb.core.mapping.MongoMappingContext;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // Annotations are important information about the code that has to be passed to the Framework
@RequestMapping("api/v1")
public class TestRestController
{
    @Autowired // REQUESTING OBJECT DEPENDENCY INJECTION | OBJECT -> CODE + DATA*
    ApplicationContext ctx;
    // ctx is the variable name | It is only a placeholder for the actual Object Reference

    @Autowired
    @Qualifier("mongoMappingContext")
    MongoMappingContext mmc;

    @Autowired // BEAN LOGIC
    @Qualifier("myNumber_2") // Field Injection
    MyNumber myNumber;

    @GetMapping("/greet")
    public ResponseEntity<?> greet() // CODE SNIPPET AS A METHOD
    {

//        AppConfig appConfig = new AppConfig(); // POJO LOGIC
//        MyNumber myNumber =  appConfig.getMyNumber(); // POJO LOGIC
//        myNumber.setI(100);

        myNumber.increment();

        MyNumber mynum2 = (MyNumber) ctx.getBean("myNumber_1"); // REQUESTING OBJECT DEPENDENCY INJECTION | OBJECT -> CODE + DATA*

//     MongoMappingContext mongoMappingContext = (MongoMappingContext) ctx.getBean("mongoMappingContext");
       List<?> listData =  mmc.getPersistentEntities().stream().toList();
       return ResponseEntity.ok(listData);
    }

     @PostMapping("/sum") // DATA DEPENDENCY INJECTION
     public ResponseEntity<String> addTwoNos(@RequestParam("a") int a,
                                             @RequestParam("b") int b,
                                             @RequestHeader("OPERATION") String operation)
     {
         return ResponseEntity.ok(operation+" Successful | The result is "+a+b);
     }

     @GetMapping("/increment")
     ResponseEntity<Integer> increment()
     {
         MyNumber myNumber = (MyNumber)  ctx.getBean("myNumber_1"); // FRESH INJECTION UPON EVERY INVOCATION
         return ResponseEntity.ok(myNumber.increment());
     }

    @GetMapping("/decrement")
    ResponseEntity<Integer> decrement()
    {
        MyNumber myNumber = (MyNumber)  ctx.getBean("myNumber_1");
        myNumber.setI(myNumber.getI()-1);
        return ResponseEntity.ok(myNumber.getI());
    }
}
