package org.txf.baxiancommoncore.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
class SrcStudent {
    String name;
}

@Data
@AllArgsConstructor
@NoArgsConstructor
class TarStudent {
    String name;
    String email;
}

class BeanCopyUtilTest {

    @Test
    void beanCopyList() {
        List<SrcStudent> srcStudentList = Arrays.asList(new SrcStudent("张三"), new SrcStudent("李四"));
        List<TarStudent> tarStudents = BeanCopyUtil.copyListProperties(srcStudentList, TarStudent::new);
        System.out.println(tarStudents);

    }
}