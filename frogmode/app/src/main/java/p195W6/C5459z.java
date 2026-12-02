package p195W6;

/* renamed from: W6.z */
/* loaded from: classes.dex */
public final class C5459z {
    /* renamed from: a */
    public static String m9036a(InterfaceC5441h interfaceC5441h) {
        String obj = interfaceC5441h.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }
}
