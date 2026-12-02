package androidx.datastore.preferences.protobuf;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p197X.C5579D;

/* renamed from: androidx.datastore.preferences.protobuf.S */
/* loaded from: classes3.dex */
public final class C6120S implements InterfaceC6129a0 {

    /* renamed from: a */
    public final AbstractC6174x f24653a;

    /* renamed from: b */
    public final C6145i0 f24654b;

    /* renamed from: c */
    public final C6158p f24655c;

    public C6120S(C6145i0 c6145i0, C6158p c6158p, AbstractC6174x abstractC6174x) {
        this.f24654b = c6145i0;
        c6158p.getClass();
        this.f24655c = c6158p;
        this.f24653a = abstractC6174x;
    }

    /* renamed from: j */
    public static C6120S m10371j(C6145i0 c6145i0, C6158p c6158p, AbstractC6174x abstractC6174x) {
        return new C6120S(c6145i0, c6158p, abstractC6174x);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: a */
    public final void mo10349a(Object obj, Object obj2) {
        AbstractC6131b0.m10392k(this.f24654b, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: b */
    public final void mo10350b(Object obj, C6112J c6112j) {
        this.f24655c.getClass();
        AbstractC0203L.m524y(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: c */
    public final int mo10351c(AbstractC6174x abstractC6174x) {
        this.f24654b.getClass();
        return abstractC6174x.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: d */
    public final void mo10352d(Object obj, C5579D c5579d, C6156o c6156o) {
        this.f24654b.getClass();
        C6145i0.m10460a(obj);
        this.f24655c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: e */
    public final void mo10353e(Object obj) {
        this.f24654b.getClass();
        C6143h0 c6143h0 = ((AbstractC6174x) obj).unknownFields;
        if (c6143h0.f24700e) {
            c6143h0.f24700e = false;
        }
        this.f24655c.getClass();
        AbstractC0203L.m524y(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: f */
    public final boolean mo10354f(Object obj) {
        this.f24655c.getClass();
        AbstractC0203L.m524y(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: g */
    public final boolean mo10355g(AbstractC6174x abstractC6174x, AbstractC6174x abstractC6174x2) {
        this.f24654b.getClass();
        return abstractC6174x.unknownFields.equals(abstractC6174x2.unknownFields);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: h */
    public final int mo10356h(AbstractC6174x abstractC6174x) {
        this.f24654b.getClass();
        C6143h0 c6143h0 = abstractC6174x.unknownFields;
        int i8 = c6143h0.f24699d;
        if (i8 != -1) {
            return i8;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < c6143h0.f24696a; i10++) {
            int i11 = c6143h0.f24697b[i10] >>> 3;
            C6140g c6140g = (C6140g) c6143h0.f24698c[i10];
            i9 += C6150l.m10484Q(3, c6140g) + C6150l.m10488U(i11) + C6150l.m10487T(2) + (C6150l.m10487T(1) * 2);
        }
        c6143h0.f24699d = i9;
        return i9;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6129a0
    /* renamed from: i */
    public final AbstractC6174x mo10357i() {
        AbstractC6174x abstractC6174x = this.f24653a;
        return AbstractC5147m.m8426E(abstractC6174x) ? abstractC6174x.m10554i() : ((AbstractC6170v) abstractC6174x.mo778c(5)).m10546b();
    }
}
