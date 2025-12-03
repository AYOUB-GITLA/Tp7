package tp7.exercice.exo2;

public class FileItem extends FsItem{
	  private long size;

	  /**
 	  * @param name
 	  * @param size
 	  */
	  public FileItem(String name, long size) {
		super(name);
		this.size = size;
	  }

	  @Override
	  public long getSize() {
		return size;
	  } 
	  

}
