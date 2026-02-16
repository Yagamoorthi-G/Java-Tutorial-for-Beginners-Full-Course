package Packages;

/*
 *      PACKAGE :
 *          package is a collection of classes, interfaces and sub - packages
 *          "package" is the keyword is to create the package
 * 
 *      Pros:
 *          we can easily maintain the classes and interfaces
 *          provides naming collision
 *          provides access protection
 * 
 * 
 *      Two -types of package :
 *          -> user deined package  - example our folder on left
 *          -> built-in package - java.lang, .util, .applet, .awt etc } javax.swing(package contains all)
 * 
 * 
 * 
 * SYNTAX :
 *      package Packagename;
 *      class classname{
 *         // mainfunction
 *      }
 * 
 *      To access a class from outside we have to add
 * 
 *      @    import packagename.classname; //if the file was in another  folder use this method, 
 *          classname obj = new  classname(); // to call method of the class
 *                      
 *                  //esle used this file as example 
 *                          both the file in same folder just add "package Packagename;" in both file is enough
 *                          
 * 
 *  to import all files "package Packagename.*;"
 * 
 * to import files in folder of subfolder use "package Packagename1.SubPackagename2;"
 *      
 */

class Package {
    public static void main(String[] args) {
        Calc obj = new Calc();
        obj.show(); 
    }
}
