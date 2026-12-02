package p304j$.util.concurrent;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.sun.misc.C8386a;
import p304j$.util.Collection;
import p304j$.util.Spliterator;
import p304j$.util.stream.Stream;
import p304j$.util.stream.StreamSupport;

/* loaded from: classes2.dex */
public class ConcurrentHashMap<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable, InterfaceC8556t {

    /* renamed from: g */
    public static final int f36451g = Runtime.getRuntime().availableProcessors();

    /* renamed from: h */
    public static final C8386a f36452h;

    /* renamed from: i */
    public static final long f36453i;

    /* renamed from: j */
    public static final long f36454j;

    /* renamed from: k */
    public static final long f36455k;

    /* renamed from: l */
    public static final long f36456l;

    /* renamed from: m */
    public static final long f36457m;

    /* renamed from: n */
    public static final int f36458n;

    /* renamed from: o */
    public static final int f36459o;
    private static final ObjectStreamField[] serialPersistentFields;
    private static final long serialVersionUID = 7249069246763182397L;

    /* renamed from: a */
    public volatile transient C8547k[] f36460a;

    /* renamed from: b */
    public volatile transient C8547k[] f36461b;
    private volatile transient long baseCount;

    /* renamed from: c */
    public volatile transient C8539c[] f36462c;
    private volatile transient int cellsBusy;

    /* renamed from: d */
    public transient KeySetView f36463d;

    /* renamed from: e */
    public transient C8554r f36464e;

    /* renamed from: f */
    public transient C8541e f36465f;
    private volatile transient int sizeCtl;
    private volatile transient int transferIndex;

    /* renamed from: i */
    public static final int m14416i(int i8) {
        return (i8 ^ (i8 >>> 16)) & Integer.MAX_VALUE;
    }

    static {
        ObjectStreamField objectStreamField = new ObjectStreamField("segments", C8549m[].class);
        Class cls = Integer.TYPE;
        serialPersistentFields = new ObjectStreamField[]{objectStreamField, new ObjectStreamField("segmentMask", cls), new ObjectStreamField("segmentShift", cls)};
        C8386a c8386a = C8386a.f36051b;
        f36452h = c8386a;
        f36453i = c8386a.m14073h(ConcurrentHashMap.class, "sizeCtl");
        f36454j = c8386a.m14073h(ConcurrentHashMap.class, "transferIndex");
        f36455k = c8386a.m14073h(ConcurrentHashMap.class, "baseCount");
        f36456l = c8386a.m14073h(ConcurrentHashMap.class, "cellsBusy");
        f36457m = c8386a.m14073h(C8539c.class, "value");
        f36458n = c8386a.m14067a();
        int m14068b = c8386a.m14068b();
        if (((m14068b - 1) & m14068b) != 0) {
            throw new ExceptionInInitializerError("array index scale not a power of two");
        }
        f36459o = 31 - Integer.numberOfLeadingZeros(m14068b);
    }

    /* renamed from: l */
    public static final int m14418l(int i8) {
        int numberOfLeadingZeros = (-1) >>> Integer.numberOfLeadingZeros(i8 - 1);
        if (numberOfLeadingZeros < 0) {
            return 1;
        }
        if (numberOfLeadingZeros >= 1073741824) {
            return 1073741824;
        }
        return numberOfLeadingZeros + 1;
    }

    /* renamed from: c */
    public static Class m14414c(Object obj) {
        Type[] actualTypeArguments;
        if (!(obj instanceof Comparable)) {
            return null;
        }
        Class<?> cls = obj.getClass();
        if (cls != String.class) {
            Type[] genericInterfaces = cls.getGenericInterfaces();
            if (genericInterfaces == null) {
                return null;
            }
            for (Type type : genericInterfaces) {
                if (type instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type;
                    if (parameterizedType.getRawType() == Comparable.class && (actualTypeArguments = parameterizedType.getActualTypeArguments()) != null && actualTypeArguments.length == 1 && actualTypeArguments[0] == cls) {
                    }
                }
            }
            return null;
        }
        return cls;
    }

    /* renamed from: k */
    public static final C8547k m14417k(C8547k[] c8547kArr, int i8) {
        return (C8547k) f36452h.m14072f(c8547kArr, (i8 << f36459o) + f36458n);
    }

    /* renamed from: b */
    public static final boolean m14413b(C8547k[] c8547kArr, int i8, C8547k c8547k) {
        return AbstractC8385a.m14032R(f36452h.f36052a, c8547kArr, (i8 << f36459o) + f36458n, c8547k);
    }

    /* renamed from: h */
    public static final void m14415h(C8547k[] c8547kArr, int i8, C8547k c8547k) {
        f36452h.m14075j(c8547kArr, (i8 << f36459o) + f36458n, c8547k);
    }

    public ConcurrentHashMap() {
    }

    public ConcurrentHashMap(int i8) {
        this(i8, 0.75f, 1);
    }

    public ConcurrentHashMap(Map<? extends K, ? extends V> map) {
        this.sizeCtl = 16;
        putAll(map);
    }

    public ConcurrentHashMap(int i8, float f8, int i9) {
        if (f8 <= 0.0f || i8 < 0 || i9 <= 0) {
            throw new IllegalArgumentException();
        }
        long j8 = (long) (((i8 < i9 ? i9 : i8) / f8) + 1.0d);
        this.sizeCtl = j8 >= 1073741824 ? 1073741824 : m14418l((int) j8);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long m14425j = m14425j();
        if (m14425j < 0) {
            return 0;
        }
        if (m14425j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) m14425j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return m14425j() <= 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004c, code lost:
    
        return (V) r1.f36488c;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public V get(Object obj) {
        int length;
        C8547k m14417k;
        Object obj2;
        int m14416i = m14416i(obj.hashCode());
        C8547k[] c8547kArr = this.f36460a;
        if (c8547kArr == null || (length = c8547kArr.length) <= 0 || (m14417k = m14417k(c8547kArr, (length - 1) & m14416i)) == null) {
            return null;
        }
        int i8 = m14417k.f36486a;
        if (i8 == m14416i) {
            Object obj3 = m14417k.f36487b;
            if (obj3 == obj || (obj3 != null && obj.equals(obj3))) {
                return (V) m14417k.f36488c;
            }
        } else if (i8 < 0) {
            C8547k mo14436a = m14417k.mo14436a(obj, m14416i);
            if (mo14436a != null) {
                return (V) mo14436a.f36488c;
            }
            return null;
        }
        while (true) {
            m14417k = m14417k.f36489d;
            if (m14417k == null) {
                return null;
            }
            if (m14417k.f36486a != m14416i || ((obj2 = m14417k.f36487b) != obj && (obj2 == null || !obj.equals(obj2)))) {
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        obj.getClass();
        C8547k[] c8547kArr = this.f36460a;
        if (c8547kArr != null) {
            C8551o c8551o = new C8551o(c8547kArr, c8547kArr.length, 0, c8547kArr.length);
            while (true) {
                C8547k m14437a = c8551o.m14437a();
                if (m14437a == null) {
                    break;
                }
                Object obj2 = m14437a.f36488c;
                if (obj2 == obj) {
                    return true;
                }
                if (obj2 != null && obj.equals(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v5) {
        return (V) m14423f(k, v5, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b4, code lost:
    
        m14420a(1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b9, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00a5, code lost:
    
        throw new java.lang.IllegalStateException("Recursive update");
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m14423f(Object obj, Object obj2, boolean z8) {
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        if (obj == null) {
            throw null;
        }
        if (obj2 == null) {
            throw null;
        }
        int m14416i = m14416i(obj.hashCode());
        C8547k[] c8547kArr = this.f36460a;
        int i8 = 0;
        while (true) {
            if (c8547kArr != null) {
                int length = c8547kArr.length;
                if (length != 0) {
                    int i9 = (length - 1) & m14416i;
                    C8547k m14417k = m14417k(c8547kArr, i9);
                    if (m14417k == null) {
                        if (m14413b(c8547kArr, i9, new C8547k(m14416i, obj, obj2))) {
                            break;
                        }
                    } else {
                        int i10 = m14417k.f36486a;
                        if (i10 == -1) {
                            c8547kArr = m14421d(c8547kArr, m14417k);
                        } else {
                            if (z8 && i10 == m14416i && (((obj5 = m14417k.f36487b) == obj || (obj5 != null && obj.equals(obj5))) && (obj6 = m14417k.f36488c) != null)) {
                                return obj6;
                            }
                            synchronized (m14417k) {
                                try {
                                    if (m14417k(c8547kArr, i9) == m14417k) {
                                        if (i10 >= 0) {
                                            i8 = 1;
                                            C8547k c8547k = m14417k;
                                            while (true) {
                                                if (c8547k.f36486a == m14416i && ((obj4 = c8547k.f36487b) == obj || (obj4 != null && obj.equals(obj4)))) {
                                                    break;
                                                }
                                                C8547k c8547k2 = c8547k.f36489d;
                                                if (c8547k2 == null) {
                                                    c8547k.f36489d = new C8547k(m14416i, obj, obj2);
                                                    break;
                                                }
                                                i8++;
                                                c8547k = c8547k2;
                                            }
                                            obj3 = c8547k.f36488c;
                                            if (!z8) {
                                                c8547k.f36488c = obj2;
                                            }
                                        } else if (m14417k instanceof C8552p) {
                                            C8553q m14444e = ((C8552p) m14417k).m14444e(m14416i, obj, obj2);
                                            if (m14444e != null) {
                                                Object obj7 = m14444e.f36488c;
                                                if (!z8) {
                                                    m14444e.f36488c = obj2;
                                                }
                                                obj3 = obj7;
                                            } else {
                                                obj3 = null;
                                            }
                                            i8 = 2;
                                        } else if (m14417k instanceof C8548l) {
                                            break;
                                        }
                                    }
                                    obj3 = null;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (i8 != 0) {
                                if (i8 >= 8) {
                                    m14427n(c8547kArr, i9);
                                }
                                if (obj3 != null) {
                                    return obj3;
                                }
                            }
                        }
                    }
                }
            }
            c8547kArr = m14422e();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m14428o(map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            m14423f(entry.getKey(), entry.getValue(), false);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        return (V) m14424g(obj, null, null);
    }

    /* renamed from: g */
    public final Object m14424g(Object obj, Object obj2, Object obj3) {
        int length;
        int i8;
        C8547k m14417k;
        boolean z8;
        Object obj4;
        C8553q m14446b;
        Object obj5;
        int m14416i = m14416i(obj.hashCode());
        C8547k[] c8547kArr = this.f36460a;
        while (true) {
            if (c8547kArr == null || (length = c8547kArr.length) == 0 || (m14417k = m14417k(c8547kArr, (i8 = (length - 1) & m14416i))) == null) {
                break;
            }
            int i9 = m14417k.f36486a;
            if (i9 == -1) {
                c8547kArr = m14421d(c8547kArr, m14417k);
            } else {
                synchronized (m14417k) {
                    try {
                        if (m14417k(c8547kArr, i8) == m14417k) {
                            z8 = true;
                            if (i9 >= 0) {
                                C8547k c8547k = null;
                                C8547k c8547k2 = m14417k;
                                while (true) {
                                    if (c8547k2.f36486a == m14416i && ((obj5 = c8547k2.f36487b) == obj || (obj5 != null && obj.equals(obj5)))) {
                                        break;
                                    }
                                    C8547k c8547k3 = c8547k2.f36489d;
                                    if (c8547k3 == null) {
                                        break;
                                    }
                                    c8547k = c8547k2;
                                    c8547k2 = c8547k3;
                                }
                                obj4 = c8547k2.f36488c;
                                if (obj3 == null || obj3 == obj4 || (obj4 != null && obj3.equals(obj4))) {
                                    if (obj2 != null) {
                                        c8547k2.f36488c = obj2;
                                    } else if (c8547k != null) {
                                        c8547k.f36489d = c8547k2.f36489d;
                                    } else {
                                        m14415h(c8547kArr, i8, c8547k2.f36489d);
                                    }
                                }
                                obj4 = null;
                            } else if (m14417k instanceof C8552p) {
                                C8552p c8552p = (C8552p) m14417k;
                                C8553q c8553q = c8552p.f36504e;
                                if (c8553q != null && (m14446b = c8553q.m14446b(m14416i, obj, null)) != null) {
                                    obj4 = m14446b.f36488c;
                                    if (obj3 == null || obj3 == obj4 || (obj4 != null && obj3.equals(obj4))) {
                                        if (obj2 != null) {
                                            m14446b.f36488c = obj2;
                                        } else if (c8552p.m14445f(m14446b)) {
                                            m14415h(c8547kArr, i8, m14419p(c8552p.f36505f));
                                        }
                                    }
                                }
                                obj4 = null;
                            } else if (m14417k instanceof C8548l) {
                                throw new IllegalStateException("Recursive update");
                            }
                        }
                        z8 = false;
                        obj4 = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z8) {
                    if (obj4 != null) {
                        if (obj2 == null) {
                            m14420a(-1L, -1);
                        }
                        return obj4;
                    }
                }
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        C8547k m14417k;
        C8547k c8547k;
        C8547k[] c8547kArr = this.f36460a;
        long j8 = 0;
        loop0: while (true) {
            int i8 = 0;
            while (c8547kArr != null && i8 < c8547kArr.length) {
                m14417k = m14417k(c8547kArr, i8);
                if (m14417k == null) {
                    i8++;
                } else {
                    int i9 = m14417k.f36486a;
                    if (i9 == -1) {
                        break;
                    }
                    synchronized (m14417k) {
                        try {
                            if (m14417k(c8547kArr, i8) == m14417k) {
                                if (i9 >= 0) {
                                    c8547k = m14417k;
                                } else {
                                    c8547k = m14417k instanceof C8552p ? ((C8552p) m14417k).f36505f : null;
                                }
                                while (c8547k != null) {
                                    j8--;
                                    c8547k = c8547k.f36489d;
                                }
                                m14415h(c8547kArr, i8, null);
                                i8++;
                            }
                        } finally {
                        }
                    }
                }
            }
            c8547kArr = m14421d(c8547kArr, m14417k);
        }
        if (j8 != 0) {
            m14420a(j8, -1);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        KeySetView keySetView = this.f36463d;
        if (keySetView != null) {
            return keySetView;
        }
        KeySetView keySetView2 = new KeySetView(this, null);
        this.f36463d = keySetView2;
        return keySetView2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        C8554r c8554r = this.f36464e;
        if (c8554r != null) {
            return c8554r;
        }
        C8554r c8554r2 = new C8554r(this);
        this.f36464e = c8554r2;
        return c8554r2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        C8541e c8541e = this.f36465f;
        if (c8541e != null) {
            return c8541e;
        }
        C8541e c8541e2 = new C8541e(this);
        this.f36465f = c8541e2;
        return c8541e2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        C8547k[] c8547kArr = this.f36460a;
        int i8 = 0;
        if (c8547kArr != null) {
            C8551o c8551o = new C8551o(c8547kArr, c8547kArr.length, 0, c8547kArr.length);
            while (true) {
                C8547k m14437a = c8551o.m14437a();
                if (m14437a == null) {
                    break;
                }
                i8 += m14437a.f36488c.hashCode() ^ m14437a.f36487b.hashCode();
            }
        }
        return i8;
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        C8547k[] c8547kArr = this.f36460a;
        int length = c8547kArr == null ? 0 : c8547kArr.length;
        C8551o c8551o = new C8551o(c8547kArr, length, 0, length);
        StringBuilder sb = new StringBuilder("{");
        C8547k m14437a = c8551o.m14437a();
        if (m14437a != null) {
            while (true) {
                Object obj = m14437a.f36487b;
                Object obj2 = m14437a.f36488c;
                if (obj == this) {
                    obj = "(this Map)";
                }
                sb.append(obj);
                sb.append('=');
                if (obj2 == this) {
                    obj2 = "(this Map)";
                }
                sb.append(obj2);
                m14437a = c8551o.m14437a();
                if (m14437a == null) {
                    break;
                }
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        V value;
        V v5;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        C8547k[] c8547kArr = this.f36460a;
        int length = c8547kArr == null ? 0 : c8547kArr.length;
        C8551o c8551o = new C8551o(c8547kArr, length, 0, length);
        while (true) {
            C8547k m14437a = c8551o.m14437a();
            if (m14437a != null) {
                Object obj2 = m14437a.f36488c;
                Object obj3 = map.get(m14437a.f36487b);
                if (obj3 == null || (obj3 != obj2 && !obj3.equals(obj2))) {
                    break;
                }
            } else {
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    K key = entry.getKey();
                    if (key == null || (value = entry.getValue()) == null || (v5 = get(key)) == null || (value != v5 && !value.equals(v5))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        int i8 = 1;
        int i9 = 0;
        while (i8 < 16) {
            i9++;
            i8 <<= 1;
        }
        int i10 = 32 - i9;
        int i11 = i8 - 1;
        C8549m[] c8549mArr = new C8549m[16];
        for (int i12 = 0; i12 < 16; i12++) {
            c8549mArr[i12] = new C8549m();
        }
        ObjectOutputStream.PutField putFields = objectOutputStream.putFields();
        putFields.put("segments", c8549mArr);
        putFields.put("segmentShift", i10);
        putFields.put("segmentMask", i11);
        objectOutputStream.writeFields();
        C8547k[] c8547kArr = this.f36460a;
        if (c8547kArr != null) {
            C8551o c8551o = new C8551o(c8547kArr, c8547kArr.length, 0, c8547kArr.length);
            while (true) {
                C8547k m14437a = c8551o.m14437a();
                if (m14437a == null) {
                    break;
                }
                objectOutputStream.writeObject(m14437a.f36487b);
                objectOutputStream.writeObject(m14437a.f36488c);
            }
        }
        objectOutputStream.writeObject(null);
        objectOutputStream.writeObject(null);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        long j8;
        long j9;
        Object obj;
        this.sizeCtl = -1;
        objectInputStream.defaultReadObject();
        long j10 = 0;
        long j11 = 0;
        C8547k c8547k = null;
        while (true) {
            Object readObject = objectInputStream.readObject();
            Object readObject2 = objectInputStream.readObject();
            j8 = 1;
            if (readObject == null || readObject2 == null) {
                break;
            }
            j11++;
            c8547k = new C8547k(m14416i(readObject.hashCode()), readObject, readObject2, c8547k);
        }
        if (j11 == 0) {
            this.sizeCtl = 0;
            return;
        }
        long j12 = (long) ((j11 / 0.75f) + 1.0d);
        int m14418l = j12 >= 1073741824 ? 1073741824 : m14418l((int) j12);
        C8547k[] c8547kArr = new C8547k[m14418l];
        int i8 = m14418l - 1;
        while (c8547k != null) {
            C8547k c8547k2 = c8547k.f36489d;
            int i9 = c8547k.f36486a;
            int i10 = i9 & i8;
            C8547k m14417k = m14417k(c8547kArr, i10);
            boolean z8 = true;
            if (m14417k == null) {
                j9 = j8;
            } else {
                Object obj2 = c8547k.f36487b;
                if (m14417k.f36486a < 0) {
                    if (((C8552p) m14417k).m14444e(i9, obj2, c8547k.f36488c) == null) {
                        j10 += j8;
                    }
                    j9 = j8;
                } else {
                    j9 = j8;
                    int i11 = 0;
                    for (C8547k c8547k3 = m14417k; c8547k3 != null; c8547k3 = c8547k3.f36489d) {
                        if (c8547k3.f36486a == i9 && ((obj = c8547k3.f36487b) == obj2 || (obj != null && obj2.equals(obj)))) {
                            z8 = false;
                            break;
                        }
                        i11++;
                    }
                    if (z8 && i11 >= 8) {
                        j10 += j9;
                        c8547k.f36489d = m14417k;
                        C8547k c8547k4 = c8547k;
                        C8553q c8553q = null;
                        C8553q c8553q2 = null;
                        while (c8547k4 != null) {
                            C8553q c8553q3 = new C8553q(c8547k4.f36486a, c8547k4.f36487b, c8547k4.f36488c, null, null);
                            c8553q3.f36510h = c8553q2;
                            if (c8553q2 == null) {
                                c8553q = c8553q3;
                            } else {
                                c8553q2.f36489d = c8553q3;
                            }
                            c8547k4 = c8547k4.f36489d;
                            c8553q2 = c8553q3;
                        }
                        m14415h(c8547kArr, i10, new C8552p(c8553q));
                    }
                }
                z8 = false;
            }
            if (z8) {
                j10 += j9;
                c8547k.f36489d = m14417k;
                m14415h(c8547kArr, i10, c8547k);
            }
            c8547k = c8547k2;
            j8 = j9;
        }
        this.f36460a = c8547kArr;
        this.sizeCtl = m14418l - (m14418l >>> 2);
        this.baseCount = j10;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p304j$.util.Map
    public V putIfAbsent(K k, V v5) {
        return (V) m14423f(k, v5, true);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p304j$.util.Map
    public boolean remove(Object obj, Object obj2) {
        obj.getClass();
        return (obj2 == null || m14424g(obj, null, obj2) == null) ? false : true;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p304j$.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        if (obj == null || obj2 == null || obj3 == null) {
            throw null;
        }
        return m14424g(obj, obj3, obj2) != null;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p304j$.util.Map
    public final Object replace(Object obj, Object obj2) {
        if (obj == null) {
            throw null;
        }
        if (obj2 == null) {
            throw null;
        }
        return m14424g(obj, obj2, null);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p304j$.util.Map, java.util.HashMap
    public final Object getOrDefault(Object obj, Object obj2) {
        V v5 = get(obj);
        return v5 == null ? obj2 : v5;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p304j$.util.Map, java.util.HashMap
    public final void forEach(BiConsumer biConsumer) {
        biConsumer.getClass();
        C8547k[] c8547kArr = this.f36460a;
        if (c8547kArr == null) {
            return;
        }
        C8551o c8551o = new C8551o(c8547kArr, c8547kArr.length, 0, c8547kArr.length);
        while (true) {
            C8547k m14437a = c8551o.m14437a();
            if (m14437a == null) {
                return;
            } else {
                biConsumer.accept(m14437a.f36487b, m14437a.f36488c);
            }
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p304j$.util.Map, java.util.HashMap
    public final void replaceAll(BiFunction biFunction) {
        biFunction.getClass();
        C8547k[] c8547kArr = this.f36460a;
        if (c8547kArr == null) {
            return;
        }
        C8551o c8551o = new C8551o(c8547kArr, c8547kArr.length, 0, c8547kArr.length);
        while (true) {
            C8547k m14437a = c8551o.m14437a();
            if (m14437a == null) {
                return;
            }
            Object obj = m14437a.f36488c;
            Object obj2 = m14437a.f36487b;
            do {
                Object apply = biFunction.apply(obj2, obj);
                apply.getClass();
                if (m14424g(obj2, apply, obj) == null) {
                    obj = get(obj2);
                }
            } while (obj != null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f0, code lost:
    
        if (r5 == null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f2, code lost:
    
        m14420a(1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        return r5;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p304j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object computeIfAbsent(Object obj, Function function) {
        C8553q m14446b;
        Object obj2;
        Object obj3;
        Object obj4;
        if (obj == null) {
            throw null;
        }
        if (function == null) {
            throw null;
        }
        int m14416i = m14416i(obj.hashCode());
        C8547k[] c8547kArr = this.f36460a;
        Object obj5 = null;
        int i8 = 0;
        while (true) {
            if (c8547kArr != null) {
                int length = c8547kArr.length;
                if (length != 0) {
                    int i9 = (length - 1) & m14416i;
                    C8547k m14417k = m14417k(c8547kArr, i9);
                    boolean z8 = true;
                    if (m14417k == null) {
                        C8548l c8548l = new C8548l();
                        synchronized (c8548l) {
                            try {
                                if (m14413b(c8547kArr, i9, c8548l)) {
                                    try {
                                        obj5 = function.apply(obj);
                                        m14415h(c8547kArr, i9, obj5 != null ? new C8547k(m14416i, obj, obj5) : null);
                                        i8 = 1;
                                    } catch (Throwable th) {
                                        m14415h(c8547kArr, i9, null);
                                        throw th;
                                    }
                                }
                            } finally {
                            }
                        }
                        if (i8 != 0) {
                        }
                    } else {
                        int i10 = m14417k.f36486a;
                        if (i10 == -1) {
                            c8547kArr = m14421d(c8547kArr, m14417k);
                        } else {
                            if (i10 == m14416i && (((obj3 = m14417k.f36487b) == obj || (obj3 != null && obj.equals(obj3))) && (obj4 = m14417k.f36488c) != null)) {
                                return obj4;
                            }
                            synchronized (m14417k) {
                                try {
                                    if (m14417k(c8547kArr, i9) == m14417k) {
                                        if (i10 >= 0) {
                                            C8547k c8547k = m14417k;
                                            i8 = 1;
                                            while (true) {
                                                if (c8547k.f36486a == m14416i && ((obj2 = c8547k.f36487b) == obj || (obj2 != null && obj.equals(obj2)))) {
                                                    break;
                                                }
                                                C8547k c8547k2 = c8547k.f36489d;
                                                if (c8547k2 == null) {
                                                    Object apply = function.apply(obj);
                                                    if (apply == null) {
                                                        obj5 = apply;
                                                    } else {
                                                        if (c8547k.f36489d != null) {
                                                            throw new IllegalStateException("Recursive update");
                                                        }
                                                        c8547k.f36489d = new C8547k(m14416i, obj, apply);
                                                        obj5 = apply;
                                                    }
                                                } else {
                                                    i8++;
                                                    c8547k = c8547k2;
                                                }
                                            }
                                            obj5 = c8547k.f36488c;
                                        } else if (m14417k instanceof C8552p) {
                                            C8552p c8552p = (C8552p) m14417k;
                                            C8553q c8553q = c8552p.f36504e;
                                            if (c8553q != null && (m14446b = c8553q.m14446b(m14416i, obj, null)) != null) {
                                                obj5 = m14446b.f36488c;
                                            } else {
                                                obj5 = function.apply(obj);
                                                if (obj5 != null) {
                                                    c8552p.m14444e(m14416i, obj, obj5);
                                                    i8 = 2;
                                                }
                                            }
                                            z8 = false;
                                            i8 = 2;
                                        } else if (m14417k instanceof C8548l) {
                                            throw new IllegalStateException("Recursive update");
                                        }
                                    }
                                    z8 = false;
                                } finally {
                                }
                            }
                            if (i8 != 0) {
                                if (i8 >= 8) {
                                    m14427n(c8547kArr, i9);
                                }
                                if (!z8) {
                                    return obj5;
                                }
                            }
                        }
                    }
                }
            }
            c8547kArr = m14422e();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00aa, code lost:
    
        throw new java.lang.IllegalStateException("Recursive update");
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p304j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        C8553q m14446b;
        Object obj2;
        if (obj == null) {
            throw null;
        }
        if (biFunction == null) {
            throw null;
        }
        int m14416i = m14416i(obj.hashCode());
        C8547k[] c8547kArr = this.f36460a;
        int i8 = 0;
        Object obj3 = null;
        int i9 = 0;
        while (true) {
            if (c8547kArr != null) {
                int length = c8547kArr.length;
                if (length != 0) {
                    int i10 = (length - 1) & m14416i;
                    C8547k m14417k = m14417k(c8547kArr, i10);
                    if (m14417k == null) {
                        break;
                    }
                    int i11 = m14417k.f36486a;
                    if (i11 == -1) {
                        c8547kArr = m14421d(c8547kArr, m14417k);
                    } else {
                        synchronized (m14417k) {
                            try {
                                if (m14417k(c8547kArr, i10) == m14417k) {
                                    if (i11 >= 0) {
                                        i9 = 1;
                                        C8547k c8547k = null;
                                        C8547k c8547k2 = m14417k;
                                        while (true) {
                                            if (c8547k2.f36486a == m14416i && ((obj2 = c8547k2.f36487b) == obj || (obj2 != null && obj.equals(obj2)))) {
                                                break;
                                            }
                                            C8547k c8547k3 = c8547k2.f36489d;
                                            if (c8547k3 == null) {
                                                break;
                                            }
                                            i9++;
                                            c8547k = c8547k2;
                                            c8547k2 = c8547k3;
                                        }
                                        obj3 = biFunction.apply(obj, c8547k2.f36488c);
                                        if (obj3 != null) {
                                            c8547k2.f36488c = obj3;
                                        } else {
                                            C8547k c8547k4 = c8547k2.f36489d;
                                            if (c8547k != null) {
                                                c8547k.f36489d = c8547k4;
                                            } else {
                                                m14415h(c8547kArr, i10, c8547k4);
                                            }
                                            i8 = -1;
                                        }
                                    } else if (m14417k instanceof C8552p) {
                                        C8552p c8552p = (C8552p) m14417k;
                                        C8553q c8553q = c8552p.f36504e;
                                        if (c8553q != null && (m14446b = c8553q.m14446b(m14416i, obj, null)) != null) {
                                            obj3 = biFunction.apply(obj, m14446b.f36488c);
                                            if (obj3 != null) {
                                                m14446b.f36488c = obj3;
                                            } else {
                                                if (c8552p.m14445f(m14446b)) {
                                                    m14415h(c8547kArr, i10, m14419p(c8552p.f36505f));
                                                }
                                                i8 = -1;
                                            }
                                        }
                                        i9 = 2;
                                    } else if (m14417k instanceof C8548l) {
                                        break;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (i9 != 0) {
                            break;
                        }
                    }
                }
            }
            c8547kArr = m14422e();
        }
        if (i8 != 0) {
            m14420a(i8, i9);
        }
        return obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0112, code lost:
    
        if (r4 == 0) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0114, code lost:
    
        m14420a(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0118, code lost:
    
        return r5;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p304j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object compute(Object obj, BiFunction biFunction) {
        C8547k c8547k;
        Object obj2;
        if (obj == null) {
            throw null;
        }
        if (biFunction == null) {
            throw null;
        }
        int m14416i = m14416i(obj.hashCode());
        C8547k[] c8547kArr = this.f36460a;
        int i8 = 0;
        Object obj3 = null;
        int i9 = 0;
        while (true) {
            if (c8547kArr != null) {
                int length = c8547kArr.length;
                if (length != 0) {
                    int i10 = (length - 1) & m14416i;
                    C8547k m14417k = m14417k(c8547kArr, i10);
                    if (m14417k == null) {
                        C8548l c8548l = new C8548l();
                        synchronized (c8548l) {
                            try {
                                if (m14413b(c8547kArr, i10, c8548l)) {
                                    try {
                                        obj3 = biFunction.apply(obj, null);
                                        if (obj3 != null) {
                                            c8547k = new C8547k(m14416i, obj, obj3);
                                            i9 = 1;
                                        } else {
                                            c8547k = null;
                                        }
                                        m14415h(c8547kArr, i10, c8547k);
                                        i8 = 1;
                                    } catch (Throwable th) {
                                        m14415h(c8547kArr, i10, null);
                                        throw th;
                                    }
                                }
                            } finally {
                            }
                        }
                        if (i8 != 0) {
                        }
                    } else {
                        int i11 = m14417k.f36486a;
                        if (i11 == -1) {
                            c8547kArr = m14421d(c8547kArr, m14417k);
                        } else {
                            synchronized (m14417k) {
                                try {
                                    if (m14417k(c8547kArr, i10) == m14417k) {
                                        if (i11 >= 0) {
                                            C8547k c8547k2 = null;
                                            C8547k c8547k3 = m14417k;
                                            i8 = 1;
                                            while (true) {
                                                if (c8547k3.f36486a == m14416i && ((obj2 = c8547k3.f36487b) == obj || (obj2 != null && obj.equals(obj2)))) {
                                                    break;
                                                }
                                                C8547k c8547k4 = c8547k3.f36489d;
                                                if (c8547k4 == null) {
                                                    Object apply = biFunction.apply(obj, null);
                                                    if (apply == null) {
                                                        obj3 = apply;
                                                    } else {
                                                        if (c8547k3.f36489d != null) {
                                                            throw new IllegalStateException("Recursive update");
                                                        }
                                                        c8547k3.f36489d = new C8547k(m14416i, obj, apply);
                                                        obj3 = apply;
                                                        i9 = 1;
                                                    }
                                                } else {
                                                    i8++;
                                                    c8547k2 = c8547k3;
                                                    c8547k3 = c8547k4;
                                                }
                                            }
                                            Object apply2 = biFunction.apply(obj, c8547k3.f36488c);
                                            if (apply2 != null) {
                                                c8547k3.f36488c = apply2;
                                                obj3 = apply2;
                                            } else {
                                                C8547k c8547k5 = c8547k3.f36489d;
                                                if (c8547k2 != null) {
                                                    c8547k2.f36489d = c8547k5;
                                                } else {
                                                    m14415h(c8547kArr, i10, c8547k5);
                                                }
                                                obj3 = apply2;
                                                i9 = -1;
                                            }
                                        } else if (m14417k instanceof C8552p) {
                                            C8552p c8552p = (C8552p) m14417k;
                                            C8553q c8553q = c8552p.f36504e;
                                            C8553q m14446b = c8553q != null ? c8553q.m14446b(m14416i, obj, null) : null;
                                            Object apply3 = biFunction.apply(obj, m14446b == null ? null : m14446b.f36488c);
                                            if (apply3 != null) {
                                                if (m14446b != null) {
                                                    m14446b.f36488c = apply3;
                                                } else {
                                                    c8552p.m14444e(m14416i, obj, apply3);
                                                    i9 = 1;
                                                }
                                            } else if (m14446b != null) {
                                                if (c8552p.m14445f(m14446b)) {
                                                    m14415h(c8547kArr, i10, m14419p(c8552p.f36505f));
                                                }
                                                i9 = -1;
                                            }
                                            obj3 = apply3;
                                            i8 = 1;
                                        } else if (m14417k instanceof C8548l) {
                                            throw new IllegalStateException("Recursive update");
                                        }
                                    }
                                } finally {
                                }
                            }
                            if (i8 != 0) {
                                if (i8 >= 8) {
                                    m14427n(c8547kArr, i10);
                                }
                            }
                        }
                    }
                }
            }
            c8547kArr = m14422e();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x00dd, code lost:
    
        throw new java.lang.IllegalStateException("Recursive update");
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p304j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        int i8;
        Object obj3;
        Object obj4 = obj2;
        if (obj == null) {
            throw null;
        }
        if (obj4 == null) {
            throw null;
        }
        if (biFunction == null) {
            throw null;
        }
        int m14416i = m14416i(obj.hashCode());
        C8547k[] c8547kArr = this.f36460a;
        int i9 = 0;
        Object obj5 = null;
        int i10 = 0;
        while (true) {
            if (c8547kArr != null) {
                int length = c8547kArr.length;
                if (length != 0) {
                    int i11 = (length - 1) & m14416i;
                    C8547k m14417k = m14417k(c8547kArr, i11);
                    i8 = 1;
                    if (m14417k == null) {
                        if (m14413b(c8547kArr, i11, new C8547k(m14416i, obj, obj4))) {
                            break;
                        }
                    } else {
                        int i12 = m14417k.f36486a;
                        if (i12 == -1) {
                            c8547kArr = m14421d(c8547kArr, m14417k);
                        } else {
                            synchronized (m14417k) {
                                try {
                                    if (m14417k(c8547kArr, i11) == m14417k) {
                                        if (i12 >= 0) {
                                            C8547k c8547k = null;
                                            C8547k c8547k2 = m14417k;
                                            i9 = 1;
                                            while (true) {
                                                if (c8547k2.f36486a == m14416i && ((obj3 = c8547k2.f36487b) == obj || (obj3 != null && obj.equals(obj3)))) {
                                                    break;
                                                }
                                                C8547k c8547k3 = c8547k2.f36489d;
                                                if (c8547k3 == null) {
                                                    c8547k2.f36489d = new C8547k(m14416i, obj, obj4);
                                                    obj5 = obj4;
                                                    i10 = 1;
                                                    break;
                                                }
                                                i9++;
                                                c8547k = c8547k2;
                                                c8547k2 = c8547k3;
                                            }
                                            Object apply = biFunction.apply(c8547k2.f36488c, obj4);
                                            if (apply != null) {
                                                c8547k2.f36488c = apply;
                                                obj5 = apply;
                                            } else {
                                                C8547k c8547k4 = c8547k2.f36489d;
                                                if (c8547k != null) {
                                                    c8547k.f36489d = c8547k4;
                                                } else {
                                                    m14415h(c8547kArr, i11, c8547k4);
                                                }
                                                obj5 = apply;
                                                i10 = -1;
                                            }
                                        } else if (m14417k instanceof C8552p) {
                                            C8552p c8552p = (C8552p) m14417k;
                                            C8553q c8553q = c8552p.f36504e;
                                            C8553q m14446b = c8553q == null ? null : c8553q.m14446b(m14416i, obj, null);
                                            Object apply2 = m14446b == null ? obj4 : biFunction.apply(m14446b.f36488c, obj4);
                                            if (apply2 != null) {
                                                if (m14446b != null) {
                                                    m14446b.f36488c = apply2;
                                                } else {
                                                    c8552p.m14444e(m14416i, obj, apply2);
                                                    i10 = 1;
                                                }
                                            } else if (m14446b != null) {
                                                if (c8552p.m14445f(m14446b)) {
                                                    m14415h(c8547kArr, i11, m14419p(c8552p.f36505f));
                                                }
                                                i10 = -1;
                                            }
                                            i9 = 2;
                                            obj5 = apply2;
                                        } else if (m14417k instanceof C8548l) {
                                            break;
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (i9 != 0) {
                                if (i9 >= 8) {
                                    m14427n(c8547kArr, i11);
                                }
                                i8 = i10;
                                obj4 = obj5;
                            }
                        }
                    }
                }
            }
            c8547kArr = m14422e();
        }
        if (i8 != 0) {
            m14420a(i8, i9);
        }
        return obj4;
    }

    public static <K> KeySetView<K, Boolean> newKeySet() {
        return new KeySetView<>(new ConcurrentHashMap(), Boolean.TRUE);
    }

    /* renamed from: e */
    public final C8547k[] m14422e() {
        while (true) {
            C8547k[] c8547kArr = this.f36460a;
            if (c8547kArr != null && c8547kArr.length != 0) {
                return c8547kArr;
            }
            int i8 = this.sizeCtl;
            if (i8 < 0) {
                Thread.yield();
            } else if (f36452h.m14069c(this, f36453i, i8, -1)) {
                try {
                    C8547k[] c8547kArr2 = this.f36460a;
                    if (c8547kArr2 != null) {
                        if (c8547kArr2.length == 0) {
                        }
                        this.sizeCtl = i8;
                        return c8547kArr2;
                    }
                    int i9 = i8 > 0 ? i8 : 16;
                    C8547k[] c8547kArr3 = new C8547k[i9];
                    this.f36460a = c8547kArr3;
                    i8 = i9 - (i9 >>> 2);
                    c8547kArr2 = c8547kArr3;
                    this.sizeCtl = i8;
                    return c8547kArr2;
                } catch (Throwable th) {
                    this.sizeCtl = i8;
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x013f, code lost:
    
        if (r1.f36462c != r6) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0141, code lost:
    
        r1.f36462c = (p304j$.util.concurrent.C8539c[]) java.util.Arrays.copyOf(r6, r7 << 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r0.m14070d(r1, r2, r4, r6) == false) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c1 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m14420a(long j8, int i8) {
        boolean z8;
        boolean z9;
        int length;
        boolean z10;
        int length2;
        int length3;
        C8539c c8539c;
        long m14425j;
        C8547k[] c8547kArr;
        int length4;
        C8547k[] c8547kArr2;
        ConcurrentHashMap<K, V> concurrentHashMap = this;
        C8539c[] c8539cArr = concurrentHashMap.f36462c;
        if (c8539cArr == null) {
            C8386a c8386a = f36452h;
            long j9 = f36455k;
            long j10 = concurrentHashMap.baseCount;
            m14425j = j10 + j8;
        }
        if (c8539cArr == null || (length3 = c8539cArr.length - 1) < 0 || (c8539c = c8539cArr[length3 & ((ThreadLocalRandom) ThreadLocalRandom.f36469f.get()).f36472b]) == null) {
            z8 = true;
        } else {
            C8386a c8386a2 = f36452h;
            long j11 = f36457m;
            long j12 = c8539c.value;
            z8 = c8386a2.m14070d(c8539c, j11, j12, j12 + j8);
            if (z8) {
                if (i8 <= 1) {
                    return;
                }
                m14425j = concurrentHashMap.m14425j();
                if (i8 < 0) {
                    return;
                }
                while (true) {
                    int i9 = concurrentHashMap.sizeCtl;
                    if (m14425j < i9 || (c8547kArr = concurrentHashMap.f36460a) == null || (length4 = c8547kArr.length) >= 1073741824) {
                        return;
                    }
                    int numberOfLeadingZeros = Integer.numberOfLeadingZeros(length4) | 32768;
                    if (i9 < 0) {
                        if ((i9 >>> 16) != numberOfLeadingZeros || i9 == numberOfLeadingZeros + 1 || i9 == numberOfLeadingZeros + 65535 || (c8547kArr2 = concurrentHashMap.f36461b) == null || concurrentHashMap.transferIndex <= 0) {
                            return;
                        }
                        if (f36452h.m14069c(concurrentHashMap, f36453i, i9, i9 + 1)) {
                            concurrentHashMap.m14426m(c8547kArr, c8547kArr2);
                        }
                    } else if (f36452h.m14069c(concurrentHashMap, f36453i, i9, (numberOfLeadingZeros << 16) + 2)) {
                        concurrentHashMap.m14426m(c8547kArr, null);
                    }
                    m14425j = concurrentHashMap.m14425j();
                }
            }
        }
        C8557u c8557u = ThreadLocalRandom.f36469f;
        int i10 = ((ThreadLocalRandom) c8557u.get()).f36472b;
        if (i10 == 0) {
            ThreadLocalRandom.m14429d();
            i10 = ((ThreadLocalRandom) c8557u.get()).f36472b;
            z8 = true;
        }
        boolean z11 = z8;
        int i11 = i10;
        while (true) {
            boolean z12 = false;
            while (true) {
                C8539c[] c8539cArr2 = concurrentHashMap.f36462c;
                if (c8539cArr2 != null && (length = c8539cArr2.length) > 0) {
                    C8539c c8539c2 = c8539cArr2[(length - 1) & i11];
                    if (c8539c2 != null) {
                        if (z11) {
                            C8386a c8386a3 = f36452h;
                            long j13 = f36457m;
                            long j14 = c8539c2.value;
                            if (c8386a3.m14070d(c8539c2, j13, j14, j14 + j8)) {
                                return;
                            }
                            if (concurrentHashMap.f36462c == c8539cArr2 && length < f36451g) {
                                if (!z12) {
                                    z12 = true;
                                } else if (concurrentHashMap.cellsBusy == 0 && c8386a3.m14069c(concurrentHashMap, f36456l, 0, 1)) {
                                    try {
                                        break;
                                    } finally {
                                    }
                                }
                            }
                        } else {
                            z11 = true;
                        }
                        int i12 = (i11 << 13) ^ i11;
                        int i13 = i12 ^ (i12 >>> 17);
                        int i14 = i13 ^ (i13 << 5);
                        ((ThreadLocalRandom) ThreadLocalRandom.f36469f.get()).f36472b = i14;
                        i11 = i14;
                    } else if (concurrentHashMap.cellsBusy == 0) {
                        C8539c c8539c3 = new C8539c(j8);
                        if (concurrentHashMap.cellsBusy == 0 && f36452h.m14069c(concurrentHashMap, f36456l, 0, 1)) {
                            try {
                                C8539c[] c8539cArr3 = concurrentHashMap.f36462c;
                                if (c8539cArr3 != null && (length2 = c8539cArr3.length) > 0) {
                                    int i15 = (length2 - 1) & i11;
                                    if (c8539cArr3[i15] == null) {
                                        c8539cArr3[i15] = c8539c3;
                                        z10 = true;
                                        if (!z10) {
                                            return;
                                        }
                                    }
                                }
                                z10 = false;
                                if (!z10) {
                                }
                            } finally {
                            }
                        }
                    }
                    z12 = false;
                    int i122 = (i11 << 13) ^ i11;
                    int i132 = i122 ^ (i122 >>> 17);
                    int i142 = i132 ^ (i132 << 5);
                    ((ThreadLocalRandom) ThreadLocalRandom.f36469f.get()).f36472b = i142;
                    i11 = i142;
                } else if (concurrentHashMap.cellsBusy == 0 && concurrentHashMap.f36462c == c8539cArr2 && f36452h.m14069c(concurrentHashMap, f36456l, 0, 1)) {
                    try {
                        if (concurrentHashMap.f36462c == c8539cArr2) {
                            C8539c[] c8539cArr4 = new C8539c[2];
                            c8539cArr4[i11 & 1] = new C8539c(j8);
                            concurrentHashMap.f36462c = c8539cArr4;
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            return;
                        }
                    } finally {
                    }
                } else {
                    C8386a c8386a4 = f36452h;
                    long j15 = f36455k;
                    long j16 = concurrentHashMap.baseCount;
                    if (c8386a4.m14070d(concurrentHashMap, j15, j16, j16 + j8)) {
                        return;
                    }
                }
                concurrentHashMap = this;
            }
        }
    }

    /* renamed from: d */
    public final C8547k[] m14421d(C8547k[] c8547kArr, C8547k c8547k) {
        int i8;
        if (c8547k instanceof C8543g) {
            C8547k[] c8547kArr2 = ((C8543g) c8547k).f36479e;
            int numberOfLeadingZeros = Integer.numberOfLeadingZeros(c8547kArr.length) | 32768;
            while (c8547kArr2 == this.f36461b && this.f36460a == c8547kArr && (i8 = this.sizeCtl) < 0 && (i8 >>> 16) == numberOfLeadingZeros && i8 != numberOfLeadingZeros + 1 && i8 != 65535 + numberOfLeadingZeros && this.transferIndex > 0) {
                if (f36452h.m14069c(this, f36453i, i8, i8 + 1)) {
                    m14426m(c8547kArr, c8547kArr2);
                    break;
                }
            }
            return c8547kArr2;
        }
        return this.f36460a;
    }

    /* renamed from: o */
    public final void m14428o(int i8) {
        int length;
        int m14418l = i8 >= 536870912 ? 1073741824 : m14418l(i8 + (i8 >>> 1) + 1);
        while (true) {
            int i9 = this.sizeCtl;
            if (i9 >= 0) {
                C8547k[] c8547kArr = this.f36460a;
                if (c8547kArr != null && (length = c8547kArr.length) != 0) {
                    if (m14418l <= i9 || length >= 1073741824) {
                        break;
                    } else if (c8547kArr == this.f36460a) {
                        if (f36452h.m14069c(this, f36453i, i9, ((Integer.numberOfLeadingZeros(length) | 32768) << 16) + 2)) {
                            m14426m(c8547kArr, null);
                        }
                    }
                } else {
                    int i10 = i9 > m14418l ? i9 : m14418l;
                    if (f36452h.m14069c(this, f36453i, i9, -1)) {
                        try {
                            if (this.f36460a == c8547kArr) {
                                this.f36460a = new C8547k[i10];
                                i9 = i10 - (i10 >>> 2);
                            }
                        } finally {
                            this.sizeCtl = i9;
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [j$.util.concurrent.k] */
    /* JADX WARN: Type inference failed for: r10v9, types: [j$.util.concurrent.k] */
    /* JADX WARN: Type inference failed for: r5v5, types: [j$.util.concurrent.k] */
    /* JADX WARN: Type inference failed for: r8v13, types: [j$.util.concurrent.k] */
    /* JADX WARN: Type inference failed for: r8v8, types: [j$.util.concurrent.k] */
    /* renamed from: m */
    public final void m14426m(C8547k[] c8547kArr, C8547k[] c8547kArr2) {
        C8547k[] c8547kArr3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        C8547k c8552p;
        C8547k c8552p2;
        C8553q c8553q;
        int i14;
        ConcurrentHashMap<K, V> concurrentHashMap = this;
        int length = c8547kArr.length;
        int i15 = f36451g;
        int i16 = i15 > 1 ? (length >>> 3) / i15 : length;
        int i17 = i16 < 16 ? 16 : i16;
        if (c8547kArr2 == null) {
            try {
                C8547k[] c8547kArr4 = new C8547k[length << 1];
                concurrentHashMap.f36461b = c8547kArr4;
                concurrentHashMap.transferIndex = length;
                c8547kArr3 = c8547kArr4;
            } catch (Throwable unused) {
                concurrentHashMap.sizeCtl = Integer.MAX_VALUE;
                return;
            }
        } else {
            c8547kArr3 = c8547kArr2;
        }
        int length2 = c8547kArr3.length;
        C8543g c8543g = new C8543g(c8547kArr3);
        int i18 = 0;
        int i19 = 0;
        boolean z8 = true;
        boolean z9 = false;
        while (true) {
            if (z8) {
                int i20 = i18 - 1;
                if (i20 >= i19 || z9) {
                    i19 = i19;
                    i18 = i20;
                } else {
                    int i21 = concurrentHashMap.transferIndex;
                    if (i21 <= 0) {
                        i18 = -1;
                    } else {
                        C8386a c8386a = f36452h;
                        int i22 = i19;
                        long j8 = f36454j;
                        if (i21 > i17) {
                            i9 = i22;
                            i10 = i21 - i17;
                            i8 = i20;
                        } else {
                            i8 = i20;
                            i9 = i22;
                            i10 = 0;
                        }
                        boolean m14069c = c8386a.m14069c(concurrentHashMap, j8, i21, i10);
                        i19 = i10;
                        if (m14069c) {
                            i18 = i21 - 1;
                        } else {
                            i19 = i9;
                            i18 = i8;
                        }
                    }
                }
                z8 = false;
            } else {
                int i23 = i19;
                C8553q c8553q2 = null;
                if (i18 < 0 || i18 >= length || (i13 = i18 + length) >= length2) {
                    i11 = length;
                    i12 = i17;
                    if (z9) {
                        concurrentHashMap.f36461b = null;
                        concurrentHashMap.f36460a = c8547kArr3;
                        concurrentHashMap.sizeCtl = (i11 << 1) - (i11 >>> 1);
                        return;
                    }
                    int i24 = i18;
                    C8386a c8386a2 = f36452h;
                    long j9 = f36453i;
                    int i25 = concurrentHashMap.sizeCtl;
                    if (!c8386a2.m14069c(concurrentHashMap, j9, i25, i25 - 1)) {
                        i18 = i24;
                    } else {
                        if (i25 - 2 != ((Integer.numberOfLeadingZeros(i11) | 32768) << 16)) {
                            return;
                        }
                        i18 = i11;
                        z8 = true;
                        z9 = true;
                    }
                } else {
                    ?? m14417k = m14417k(c8547kArr, i18);
                    if (m14417k == 0) {
                        z8 = m14413b(c8547kArr, i18, c8543g);
                        i11 = length;
                        i12 = i17;
                    } else {
                        int i26 = m14417k.f36486a;
                        if (i26 == -1) {
                            i11 = length;
                            i12 = i17;
                            z8 = true;
                        } else {
                            synchronized (m14417k) {
                                try {
                                    if (m14417k(c8547kArr, i18) == m14417k) {
                                        if (i26 >= 0) {
                                            int i27 = i26 & length;
                                            C8553q c8553q3 = m14417k;
                                            for (C8553q c8553q4 = m14417k.f36489d; c8553q4 != null; c8553q4 = c8553q4.f36489d) {
                                                int i28 = c8553q4.f36486a & length;
                                                if (i28 != i27) {
                                                    c8553q3 = c8553q4;
                                                    i27 = i28;
                                                }
                                            }
                                            if (i27 == 0) {
                                                c8553q = null;
                                                c8553q2 = c8553q3;
                                            } else {
                                                c8553q = c8553q3;
                                            }
                                            C8547k c8547k = m14417k;
                                            while (c8547k != c8553q3) {
                                                int i29 = c8547k.f36486a;
                                                Object obj = c8547k.f36487b;
                                                int i30 = length;
                                                Object obj2 = c8547k.f36488c;
                                                if ((i29 & i30) == 0) {
                                                    i14 = i17;
                                                    c8553q2 = new C8547k(i29, obj, obj2, c8553q2);
                                                } else {
                                                    i14 = i17;
                                                    c8553q = new C8547k(i29, obj, obj2, c8553q);
                                                }
                                                c8547k = c8547k.f36489d;
                                                length = i30;
                                                i17 = i14;
                                            }
                                            i11 = length;
                                            i12 = i17;
                                            m14415h(c8547kArr3, i18, c8553q2);
                                            m14415h(c8547kArr3, i13, c8553q);
                                            m14415h(c8547kArr, i18, c8543g);
                                        } else {
                                            i11 = length;
                                            i12 = i17;
                                            if (m14417k instanceof C8552p) {
                                                C8552p c8552p3 = (C8552p) m14417k;
                                                C8553q c8553q5 = null;
                                                C8553q c8553q6 = null;
                                                C8547k c8547k2 = c8552p3.f36505f;
                                                int i31 = 0;
                                                int i32 = 0;
                                                C8553q c8553q7 = null;
                                                while (c8547k2 != null) {
                                                    C8552p c8552p4 = c8552p3;
                                                    int i33 = c8547k2.f36486a;
                                                    C8553q c8553q8 = new C8553q(i33, c8547k2.f36487b, c8547k2.f36488c, null, null);
                                                    if ((i33 & i11) == 0) {
                                                        c8553q8.f36510h = c8553q6;
                                                        if (c8553q6 == null) {
                                                            c8553q2 = c8553q8;
                                                        } else {
                                                            c8553q6.f36489d = c8553q8;
                                                        }
                                                        i31++;
                                                        c8553q6 = c8553q8;
                                                    } else {
                                                        c8553q8.f36510h = c8553q5;
                                                        if (c8553q5 == null) {
                                                            c8553q7 = c8553q8;
                                                        } else {
                                                            c8553q5.f36489d = c8553q8;
                                                        }
                                                        i32++;
                                                        c8553q5 = c8553q8;
                                                    }
                                                    c8547k2 = c8547k2.f36489d;
                                                    c8552p3 = c8552p4;
                                                }
                                                C8552p c8552p5 = c8552p3;
                                                if (i31 <= 6) {
                                                    c8552p = m14419p(c8553q2);
                                                } else {
                                                    c8552p = i32 != 0 ? new C8552p(c8553q2) : c8552p5;
                                                }
                                                if (i32 <= 6) {
                                                    c8552p2 = m14419p(c8553q7);
                                                } else {
                                                    c8552p2 = i31 != 0 ? new C8552p(c8553q7) : c8552p5;
                                                }
                                                m14415h(c8547kArr3, i18, c8552p);
                                                m14415h(c8547kArr3, i13, c8552p2);
                                                m14415h(c8547kArr, i18, c8543g);
                                            }
                                        }
                                        z8 = true;
                                    } else {
                                        i11 = length;
                                        i12 = i17;
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                }
                concurrentHashMap = this;
                i19 = i23;
                length = i11;
                i17 = i12;
            }
        }
    }

    /* renamed from: j */
    public final long m14425j() {
        C8539c[] c8539cArr = this.f36462c;
        long j8 = this.baseCount;
        if (c8539cArr != null) {
            for (C8539c c8539c : c8539cArr) {
                if (c8539c != null) {
                    j8 += c8539c.value;
                }
            }
        }
        return j8;
    }

    /* renamed from: n */
    public final void m14427n(C8547k[] c8547kArr, int i8) {
        int length = c8547kArr.length;
        if (length < 64) {
            m14428o(length << 1);
            return;
        }
        C8547k m14417k = m14417k(c8547kArr, i8);
        if (m14417k == null || m14417k.f36486a < 0) {
            return;
        }
        synchronized (m14417k) {
            try {
                if (m14417k(c8547kArr, i8) == m14417k) {
                    C8553q c8553q = null;
                    C8553q c8553q2 = null;
                    C8547k c8547k = m14417k;
                    while (c8547k != null) {
                        C8553q c8553q3 = new C8553q(c8547k.f36486a, c8547k.f36487b, c8547k.f36488c, null, null);
                        c8553q3.f36510h = c8553q2;
                        if (c8553q2 == null) {
                            c8553q = c8553q3;
                        } else {
                            c8553q2.f36489d = c8553q3;
                        }
                        c8547k = c8547k.f36489d;
                        c8553q2 = c8553q3;
                    }
                    m14415h(c8547kArr, i8, new C8552p(c8553q));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [j$.util.concurrent.k] */
    /* renamed from: p */
    public static C8547k m14419p(C8553q c8553q) {
        C8547k c8547k = null;
        C8547k c8547k2 = null;
        for (C8553q c8553q2 = c8553q; c8553q2 != null; c8553q2 = c8553q2.f36489d) {
            C8547k c8547k3 = new C8547k(c8553q2.f36486a, c8553q2.f36487b, c8553q2.f36488c);
            if (c8547k2 == null) {
                c8547k = c8547k3;
            } else {
                c8547k2.f36489d = c8547k3;
            }
            c8547k2 = c8547k3;
        }
        return c8547k;
    }

    public static class KeySetView<K, V> extends AbstractC8538b implements Set<K>, Serializable, p304j$.util.Set<K> {
        private static final long serialVersionUID = 7249069246763182397L;

        /* renamed from: b */
        public final Boolean f36466b;

        @Override // java.util.Collection, p304j$.util.Collection
        public final /* synthetic */ Stream parallelStream() {
            Stream stream;
            stream = StreamSupport.stream(Collection.EL.m14401b(this), true);
            return stream;
        }

        @Override // java.util.Collection
        public final /* synthetic */ java.util.stream.Stream parallelStream() {
            Stream stream;
            stream = StreamSupport.stream(Collection.EL.m14401b(this), true);
            return Stream.Wrapper.convert(stream);
        }

        @Override // java.util.Collection, p304j$.util.Collection
        public final /* synthetic */ boolean removeIf(Predicate predicate) {
            return Collection.CC.$default$removeIf(this, predicate);
        }

        @Override // java.util.Collection, java.lang.Iterable, java.util.Set
        public final /* synthetic */ Spliterator spliterator() {
            return Spliterator.Wrapper.convert(spliterator());
        }

        @Override // java.util.Collection, p304j$.util.Collection
        public final /* synthetic */ Stream stream() {
            return Collection.CC.$default$stream(this);
        }

        @Override // java.util.Collection
        public final /* synthetic */ java.util.stream.Stream stream() {
            return Stream.Wrapper.convert(Collection.CC.$default$stream(this));
        }

        @Override // java.util.Collection, p304j$.util.Collection
        public final /* synthetic */ Object[] toArray(IntFunction intFunction) {
            Object[] array;
            array = toArray((Object[]) intFunction.apply(0));
            return array;
        }

        public KeySetView(ConcurrentHashMap concurrentHashMap, Boolean bool) {
            super(concurrentHashMap);
            this.f36466b = bool;
        }

        @Override // p304j$.util.concurrent.AbstractC8538b, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return this.f36476a.containsKey(obj);
        }

        @Override // p304j$.util.concurrent.AbstractC8538b, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return this.f36476a.remove(obj) != null;
        }

        @Override // p304j$.util.concurrent.AbstractC8538b, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            ConcurrentHashMap concurrentHashMap = this.f36476a;
            C8547k[] c8547kArr = concurrentHashMap.f36460a;
            int length = c8547kArr == null ? 0 : c8547kArr.length;
            return new C8544h(c8547kArr, length, length, concurrentHashMap, 0);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean add(K k) {
            Boolean bool = this.f36466b;
            if (bool != null) {
                return this.f36476a.m14423f(k, bool, true) == null;
            }
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection, java.util.Set
        public final boolean addAll(java.util.Collection collection) {
            Boolean bool = this.f36466b;
            if (bool == null) {
                throw new UnsupportedOperationException();
            }
            Iterator it = collection.iterator();
            boolean z8 = false;
            while (it.hasNext()) {
                if (this.f36476a.m14423f(it.next(), bool, true) == null) {
                    z8 = true;
                }
            }
            return z8;
        }

        @Override // java.util.Collection, java.util.Set
        public final int hashCode() {
            Object it = iterator();
            int i8 = 0;
            while (((AbstractC8537a) it).hasNext()) {
                i8 += ((C8544h) it).next().hashCode();
            }
            return i8;
        }

        @Override // java.util.Collection, java.util.Set
        public final boolean equals(Object obj) {
            if (!(obj instanceof Set)) {
                return false;
            }
            Set set = (Set) obj;
            if (set != this) {
                return containsAll(set) && set.containsAll(this);
            }
            return true;
        }

        @Override // java.util.Collection, java.lang.Iterable, java.util.Set, p304j$.util.Collection, p304j$.util.List, p304j$.lang.Iterable
        public final p304j$.util.Spliterator spliterator() {
            ConcurrentHashMap concurrentHashMap = this.f36476a;
            long m14425j = concurrentHashMap.m14425j();
            C8547k[] c8547kArr = concurrentHashMap.f36460a;
            int length = c8547kArr == null ? 0 : c8547kArr.length;
            return new C8545i(c8547kArr, length, 0, length, m14425j < 0 ? 0L : m14425j, 0);
        }

        @Override // java.lang.Iterable, p304j$.util.Collection, p304j$.lang.Iterable
        public final void forEach(Consumer consumer) {
            consumer.getClass();
            C8547k[] c8547kArr = this.f36476a.f36460a;
            if (c8547kArr == null) {
                return;
            }
            C8551o c8551o = new C8551o(c8547kArr, c8547kArr.length, 0, c8547kArr.length);
            while (true) {
                C8547k m14437a = c8551o.m14437a();
                if (m14437a == null) {
                    return;
                } else {
                    consumer.accept(m14437a.f36487b);
                }
            }
        }
    }
}
