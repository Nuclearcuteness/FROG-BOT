package p382r6;

/* renamed from: r6.a */
/* loaded from: classes3.dex */
public final class C10798a implements InterfaceC10801d {

    /* renamed from: a */
    public final int f45974a;

    public C10798a(int i8) {
        this.f45974a = i8;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC10801d.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC10801d)) {
            return false;
        }
        C10798a c10798a = (C10798a) ((InterfaceC10801d) obj);
        if (this.f45974a != c10798a.f45974a) {
            return false;
        }
        Object obj2 = EnumC10800c.f45976m;
        c10798a.getClass();
        return obj2.equals(obj2);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (14552422 ^ this.f45974a) + (EnumC10800c.f45976m.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f45974a + "intEncoding=" + EnumC10800c.f45976m + ')';
    }
}
