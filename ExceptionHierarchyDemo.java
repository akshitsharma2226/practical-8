class BaseException extends Exception {
    BaseException(String msg) { super(msg); }
}

class MidException extends BaseException {
    MidException(String msg) { super(msg); }
}

class TopException extends MidException {
    TopException(String msg) { super(msg); }
}

class A {
    void show() throws BaseException {
        throw new BaseException("Exception from A");
    }
}

class B extends A {
    void show() throws MidException {
        throw new MidException("Exception from B");
    }
}

class C extends B {
    void show() throws TopException {
        throw new TopException("Exception from C");
    }
}

public class ExceptionHierarchyDemo {
    public static void main(String[] args) {
        try {
            A obj = new C();
            obj.show();
        }
        catch (TopException e) {
            System.out.println(e.getMessage());
        }
        catch (MidException e) {
            System.out.println(e.getMessage());
        }
        catch (BaseException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Finally block executed.");
        }
    }
}

