package p195W6;

/* renamed from: W6.y */
/* loaded from: classes.dex */
public abstract class AbstractC5458y {

    /* renamed from: a */
    public static final C5459z f22114a;

    static {
        C5459z c5459z = null;
        try {
            c5459z = (C5459z) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c5459z == null) {
            c5459z = new C5459z();
        }
        f22114a = c5459z;
    }

    /* renamed from: a */
    public static C5438e m9035a(Class cls) {
        f22114a.getClass();
        return new C5438e(cls);
    }
}
