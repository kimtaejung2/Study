//    컴파일 - 코드를 기계어로 번역하는 과정.
//    문법, 타입 검사 및 목적 코드 생성
//
//    런타임 - 프로그램이 실제로 실행되는 시간
//    변수에 값 할당
//    함수 호출
//    동적 메모리 할당
//
//    바인딩 --- 프로그램의 요소를 실제 메모리 주소나 값과 연결하는 과정
//       -- 정적 바인딩 - 컴파일 타임 ex) static, final, private
//        - 동적 바인딩 - 런타임 ex) overriding instance method
//
//    예외처리 - 일반 예외 클래스 ex
//               - InterruptedException: Thread.sleep 메서드 사용시 필수 예외 처리.
//               - ClassNotFoundException: 클래스 동적 바인딩 과정에 클래스가 존재하지 않을 경우 발생.
//               - IOException: 입출력 실행시 필수 에외 처리.
//               - FileNotFoundException: 파일을 읽을때 해당 경로에 파일이 존재하지 않을 경우 발생.
//               - CloneNotSupportedException: Object클래스의 clone()메서드는 자신의 객체를 복사한 클론을 리턴하는데
//               이때 복사할 클래스는 반드시 Cloneable인터페이스를 상속하 여 복사 기능을 제공하는 클래스로 만들어야 하는데 그러지 않을 경우 발생.
//           - 실행 예외 클래스 ex
//               - ArithmeticException: 연산(arithmetic) 오류시 발생.
//               - ClassCastException: 클래스 간의 다운 캐스팅이 불가능할때 시도시 발생.
//               - ArrayIndexOutOfBoundsException: 배열의 인덱스 범위를 벗어날 때 발생.
//               - NumberFormatException: 문자열 변환 오류시 발생.
//               - NullPointerException: 참조 변수가 객체를 가리키고 있지 않을 때 필드나 메서드에 접근 할 때 발생.
//           - 문법
//               - try{}catch(예외 처리){}finally{}
//               - try에는 예외 처리가 발생할 코드, catch에는 예외 처리할 코드, finally에는 예외 상관 없이 실행할 코드.
//               - finally는 대표적으로 리소스 자동 해제하는 기능을 함. -> 안 쓰는 자원을 반납하여 메모리 공간 확보.
//
//    Thread - 중앙 처리 장치(CPU)를 사용하는 최소 단위
//               - CPU는 동작 속도가 빠르기 때문에 데이터 저장 역할을 주로 하는 느린 하드 디스크가 아닌 메모리를 통해 빠르게 동작한다.
//               - 그리고 하드 디스크에 저장된 프로그램이 실행되기 위해서는 먼저 프로그램을 메모리에 로딩하는 과정을 거쳐 프로세스 상태로
//                 만들어야 한다.
//               - 그리고 프로세스 안에 있는 thread가 실제 CPU를 사용함.
//               - 동시성 vs 병렬성
//                   - 동시성(작업 > 코어): 작업을 번 갈아가며 실행하기 때문에 동시에 실행되는 것척럼 보임. ex) 웹 서버의 다중 요청 처리
//                   - 병렬성(작업 < 코어): 여러 코어에서 실제로 동시에 실행. ex) 대규모 데이터 병렬 연산
//               - Thread의 참좃값 가져오기: static Thread Thread.currentThread()
//               - 실행중인 Thread의 개수 가져오기: static  int Thread.activeCount()
//               - Thread의 이름 지정 및 가져오기: String setName(String name), String getName()
//               - Thread의 우선순위(1~10, 10이 제일 높음) 지정 및 가져오기: void setPriority(int priority), int getPriority()
//               - Thread의 데몬 설정: 일반 thread가 종료되면 함께 종료되는 thread.
//                   - 데몬 thread 설정: void setDemon(boolean on)
//                   - 데몬 thread 설정 확인: boolean isDemon()
//                   - sta
//               - Thread의 동기화: 하나의 작업이 완전히 완료된 이후 다른 작업을 수행하는 것. (비동기는 그 반대)
//                                 같은 객체를 사용하는 경우 그 사용이 끝날 때 까지 한 쪽은 BLOCKED 상태로 대기하기 때문에 동시에 실행
//                                 할 수 없음.
//                   - 메서드 동기화: 접근 지정자 synchronized 리턴 타입 메서드명(입력매개변수){동기화 코드}
//                   - 블록 동기화: synchronized (객체){동기화 코드}
//               - Thread의 상태 값 불러오기: Thread.State getState()
//               - NEW: 처음 객채가 생성되었을 때의 상태.
//               - RUNNABLE: 이후 start()메서드로 실행 했을 때의 상태.
//               - TERMINATED: 이후 run()메서드가 종료되었을 때의 상태.
//               - TIMED_WAITING: Thread.sleep(long millis), join(long millis)메서드가 호출 되었을 때의 일시정지 상태.
//               - BLOCKED: 동기화 메서드, 블록을 실행하기 위해 먼저 실행 중인 thread의 실행 완료를 대기하고 있을 때의 일시정지 상태.
//               - WAITING: 시간 정보가 없는 join()메서드가 호출되거나 wait()메서드가 호출 되었을 때의 상태.
//
//    제네릭 - 동일한 이름의 메서드로 다양한 타입의 매개변수를 받기 위해 오버로딩을 여러번 수행해야 하지만 이런 비효율성을 해결해주는 요소.
//               - 객체의 경우 모든 자바 클래스의 최상위인 object 타입으로 선언.
//               - 제네릭 타입 변수: T(타입), K(키), V(깂), N(숫자), E(원소)
//               - 접근 지정자 class 클래스명<T, K>{}, 접근지정자 interface<T>
//               - 접근 지정자 <T> T 메서드명(T 매개변수명){}, 접근 지정자 <T> void 메서드명 (T 매개변수명){}
//          - 상속
//               - 접근 지정자 class 클래스명 <T extends 최상위 클래스/인터페이스>
//                ex) class A{}
//                    class B extends A{}
//                    class C extends B{}
//
//                    <A>: A인 객체만 가능
//                    <?>: 모든 객체 가능
//                    <? extends B>: B와 B의 자식 클래스인 객체만 가능
//                    <? super B>: B와 B의 부모 클래스인 객체만 가능
//
//    컬렉션 프레임 워크 - 여러 개의 데이터 묶음 자료를 효과적으로 처리하기 위해 구조화된 클래스 또는 인터페이스의 모음.
//                      - asList(): List<E> 참조 변수 = Arrays.asList(index1, ...);
//                          - 컬렉션 객체인데도 저장 공간 크기가 정적임, 배열을 List<E>로 래핑만 해놓은 것.
//                      - List<E>: 배열과 비슷하지만 저장 공간 크기가 동적임, 기본 공간은 10.
//                          - ArrayList<E>: List<E> 참조 변수 = new ArrayList<E>(size);
//                          - Vector<E>: List<E> 참조 변수 = new Vector<E>(size);
//                          - LinkedList<E>: List<E> 참조 변수 = new LinkedList<E>(size);
//                          - 주요 메서드: add(E element), add(int index, E element), set(int index, E element), remove(int index),
//                                       remove(Object o), clear(), size(), toArray()
//                          - 사용 시점: ArrayList -> 데이터 접근이 많고 삽입/삭제가 적을 때.
//                                      Vector -> 멀티스레드 환경에서 동기화가 필요할 때
//                                       LinkedList -> 삽입/삭제가 빈번할 때.
//                      - Set<E>: 동일한 타입의 묶음이지만 인덱스 정보를 포함하고 있지 않기 때문에 중복된 데이터의 저장이 허용되지 않는다.
//                          - HashSet<E>: Set<E> 참조 변수 = new HashSet<E>();
//                          - LinkedHashSet<E>: Set<E> 참조 변수 = new LinkedHashSet<E>();
//                          - TreeSet<E>: Set<E> 참조 변수 = new TreeSet<E>(); TreeSet<E> 참조 변수 = new TreeSet<>();로 선언하면 더 많은 메서드 사용이 가능.
//                              - 주요 메서드: first(), last(), lower(E element), higher(E element), floor(E element),
//                                            ceiling(E element), pollFirst(), pollLast(), headSet(E toElement),
//                                             headSet(E toElement, boolean inclusive), tailSet(E fromElement), descendingSet()
//                          - 주요 메서드: add(E element), remove(Object o), clear(), isEmpty(), contains(Object o), size(),
//                                       iterator(), toArray()
//                          - Iterator<E> 참조 변수 = 참조 변수(Set).iterator(); -> set안에 데이터를 추출하는 객체 생성.
//                          - 사용 시점: HashSet -> 순서 상관 없이 성능이 중요할 때.
//                                      LinkedHashSet -> 삽입된 순서를 유지하며 성능이 중요할 때.
//                                       TreeSet -> 정렬된 상태 유지가 필요할 때.(기본 오름차순)
//                      - Map<K, V>: Key와 Value를 한 쌍으로 데이터를 저장하는 것. Key는 중복이 안 되지만 Value는 가능.
//                          - HashMap
//                          - LinkedHashMap
//                          - HashTable
//                          - TreeMap
//                          - 주요 메서드: put(K key, V value), replace(K key, V value), get(Object key), containsKey(Object key),
//                                       containsValue(Object value), keySet(), entrySet(), size(), remove(Object key), remove(Object key, Object value)
//                          - 사용 시점: HashMap -> 순서 상관 없이 성능이 중요할 때.
//                                      LinkedHashMap -> 삽인된 순서를 유지하며 성능이 중요할 때.
//                                       HashTable -> 멀티스테드 환경에서 동기화가 필요할 때.
//                                        TreeMap -> 정렬된 키가 필요할 때.
//                      - Stack<E>: LIFO(last in first out), 즉 후입선출의 자료구조를 구현한 컬렉션
//                          - 주요 메서드: push(E item), peek(), search(Object o), pop(), empty()
//                      - Queue<E>: FIFO(first in first out), stack과 반대로 선입선출의 자료구조.
//                          - 주요 메서드: add(E item), element(), remove() -> 예외 처리 기능 미포함
//                                       offer(E item), peek(), poll() -> 예외 처리 기능 포함
//                          - 예외 처리 기능 미포함 메서드를 사용하면 NoSuchElementException 발생시 프로그램이 강제 종료 되기 때문에,
//                            예외 처리 기능을 가진 메서드를 사용하여 null을 반환하면 안전함.
//    입출력 생략.

class MyData {
    boolean flag = false;
    synchronized void printA(){
        while(flag){
            try {wait();} catch (InterruptedException e) {}
        }
        System.out.println("A");
        notify();
        flag = true;
    }

    synchronized void printB(){
        while(!flag){
            try {wait();} catch (InterruptedException e) {}
        }
        System.out.println("B");
        notify();
        flag = false;
    }
}

class ThreadA extends Thread {
    MyData myData;
    public ThreadA(MyData myData) {
        this.myData = myData;
    }
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            myData.printA();
            try{Thread.sleep(500);}catch(InterruptedException e){}
        }
    }
}

class ThreadB extends Thread {
    MyData myData;
    public ThreadB(MyData myData) {
        this.myData = myData;
    }
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            myData.printB();
            try{Thread.sleep(500);}catch(InterruptedException e){}
        }
    }
}

public class Logic{
    public static void main(String[] args) {
        MyData myData = new MyData();
        Thread t1 = new ThreadA(myData);
        Thread t2 = new ThreadB(myData);

        t1.start();
        t2.start();
    }
}