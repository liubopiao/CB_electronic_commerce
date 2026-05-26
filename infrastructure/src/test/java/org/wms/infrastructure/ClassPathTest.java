package org.wms.infrastructure;

import java.io.File;

public class ClassPathTest {
//    public static void main(String[] args) {
//        String classpath = System.getProperty("java.class.path");
//        for (String path : classpath.split(File.pathSeparator)) {
//            System.out.println(path);
//        }
//    }

    public static void main(String[] args) throws Exception {
        Class i = Integer.class;
        Class n = i.getSuperclass();
        System.out.println(n);
        Class o = n.getSuperclass();
        System.out.println(o);
        System.out.println(o.getSuperclass());
    }
}
