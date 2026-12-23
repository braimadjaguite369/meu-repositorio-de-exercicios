/**
 * EmptyCollectionException
 */
package djaguite.collections.exceptions;

public class EmptyCollectionException extends Exception{

    public EmptyCollectionException() {
        super();
    }
    public EmptyCollectionException(String message){
            super(message);
    }
        
}
