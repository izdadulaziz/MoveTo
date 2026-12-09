

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class MoveTo{

  public static final String VERSION = "v2.0";
  public static final String FILE_CONFIG = "/.mvto.properties";

  public static String getPathConfig(){
    String home = System.getProperty("user.home");
    return home + MoveTo.FILE_CONFIG;
  }

  public static String getWorkingDirectory(){
    return System.getProperty("user.dir");
  }

  public static Properties loadProperties() throws Exception {
    Properties config = new Properties();

    if(Files.exists(Path.of(MoveTo.getPathConfig()))){
      try(InputStream input = Files.newInputStream(Path.of(MoveTo.getPathConfig()))){
        config.load(input);
      }

    }else{
      Files.createFile(Path.of(MoveTo.getPathConfig()));

      try(InputStream input = Files.newInputStream(Path.of(MoveTo.getPathConfig()))){
        config.load(input);
      }
    }
    
    return config;

  }

  public static boolean storeProperties(Properties prop) throws Exception{
    try(OutputStream out = Files.newOutputStream(Path.of(MoveTo.getPathConfig()))){
      prop.store(out, "Store properties");

      return true;

    }catch(Exception e){
      return false;
    }
  }

  public static boolean add(String alias, String path){
    
    try{
      Properties config = MoveTo.loadProperties();
      config.setProperty(alias, path);

      return MoveTo.storeProperties(config);

    }catch(Exception e){
      return false;
    }


  }

  public static boolean remove(String alias){

    try {

      Properties config = MoveTo.loadProperties();
      config.remove(alias);

      return MoveTo.storeProperties(config);

    } catch (Exception e) {
      return false;
    }

  }

  public static boolean set(String alias, String path){
    return MoveTo.add(alias, path);
  }

  public static String get(String alias){
    

    try {
      Properties config = MoveTo.loadProperties();

      return config.getProperty(alias);

    } catch (Exception e) {
      return null;
    }
  }

  public static String list(){
    
    try{
      Properties config = MoveTo.loadProperties();
      StringBuilder sb = new StringBuilder();
      
      if(config.isEmpty()) return "mvto : Empty";

      for(String alias : config.stringPropertyNames()){
        String path = config.getProperty(alias);
        sb.append(alias + "=" + path + "\n");
      }

      return sb.toString();

    } catch (Exception e) {
      return "mvto : Error open file mvto.properties";
    }
  }


  public static void help(){
    System.out.println("mvto usage: mvto [option]\nOPTION : \n\thelp -> print this\n\tversion -> print version\n\tlist -> print all alias\n\tadd [alias] [path] -> add alias\n\tremove [alias] -> remove alias\n\tset [alias] [new-path] -> set alias with new path\n\tget [alias] -> print path of alias\n\tfile -> print path of file config\n\tworking-directory -> print present working directory");
  }

  public static void version(){
    System.out.println("mvto : " + MoveTo.VERSION);
  }

  public static void file(){
    System.err.println(MoveTo.getPathConfig());
  }

  public static void workingDirectory(){
    System.err.println(MoveTo.getWorkingDirectory());
  }

  public static void run(String[] args){
    if(args.length == 1){

      if(args[0].equals("help")){
        MoveTo.help();

      }else if(args[0].equals("version")){
        MoveTo.version();

      }else if(args[0].equals("list")){
        System.out.println(MoveTo.list());

      }else if(args[0].equals("file")){
        MoveTo.file();

      }else if(args[0].equals("working-directory")){
        MoveTo.workingDirectory();

      }else{
        System.out.println(MoveTo.get(args[0]));
      }


    }else if(args.length == 2){
      
      if(args[0].equals("remove") && args[1] != null){
        boolean result = MoveTo.remove(args[1]);

        if(result){
          System.out.println("mvto : remove " + args[1]);
        }else{
          System.out.println("mvto : error remove " + args[1]);
        }
      }else if(args[0].equals("get") && args[1] != null){
        System.err.println(MoveTo.get(args[1]));
      }else{
        System.err.println("mvto : use mvto help");
      }

    }else if(args.length == 3){
      
      if(args[0].equals("add") && args[1] != null && args[2] != null){
        boolean result = MoveTo.add(args[1], args[2]);

        if(result){
          System.err.println("mvto : add " + args[1]);

        }else{
          System.err.println("mvto : error add " + args[1]);

        }
      }else if(args[0].equals("set") && args[1] != null && args[2] != null){
        boolean result = MoveTo.set(args[1], args[2]);

        if(result){
          System.err.println("mvto : set " + args[1]);

        }else{
          System.err.println("mvto : error set " + args[1]);

        }

      }
    }else{
      System.out.println("mvto : use mvto help");
    }
  }
}
