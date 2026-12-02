package p003A2;

import android.content.Context;
import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory;
import java.util.HashMap;
import p072I2.InterfaceC1746r;
import p125O4.C3317Q2;
import p194W5.C5429g;
import p225a2.InterfaceC5883g;
import p292h6.InterfaceC7622h;
import p297i2.C7745A;
import p297i2.C7752b;
import p349o.AbstractC10303E;

/* renamed from: A2.s */
/* loaded from: classes3.dex */
public final class C0093s {

    /* renamed from: a */
    public boolean f336a;

    /* renamed from: b */
    public final Object f337b;

    /* renamed from: c */
    public final Object f338c;

    /* renamed from: d */
    public Object f339d;

    /* renamed from: e */
    public Object f340e;

    /* renamed from: f */
    public Object f341f;

    /* renamed from: g */
    public Object f342g;

    public C0093s(Context context) {
        this.f337b = context;
        this.f338c = C7752b.f31701c;
        this.f340e = C7745A.f31652a;
        this.f341f = C7745A.f31653b;
    }

    /* renamed from: a */
    public InterfaceC0038G m323a(int i8) {
        InterfaceC7622h interfaceC7622h;
        InterfaceC7622h c0091r;
        HashMap hashMap = (HashMap) this.f339d;
        InterfaceC0038G interfaceC0038G = (InterfaceC0038G) hashMap.get(Integer.valueOf(i8));
        if (interfaceC0038G != null) {
            return interfaceC0038G;
        }
        HashMap hashMap2 = (HashMap) this.f338c;
        InterfaceC7622h interfaceC7622h2 = (InterfaceC7622h) hashMap2.get(Integer.valueOf(i8));
        if (interfaceC7622h2 == null) {
            final InterfaceC5883g interfaceC5883g = (InterfaceC5883g) this.f340e;
            interfaceC5883g.getClass();
            if (i8 == 0) {
                final Class asSubclass = DashMediaSource$Factory.class.asSubclass(InterfaceC0038G.class);
                final int i9 = 0;
                interfaceC7622h = new InterfaceC7622h() { // from class: A2.q
                    @Override // p292h6.InterfaceC7622h
                    public final Object get() {
                        switch (i9) {
                            case 0:
                                return C0097u.m334a((Class) asSubclass, interfaceC5883g);
                            case 1:
                                return C0097u.m334a((Class) asSubclass, interfaceC5883g);
                            case 2:
                                return C0097u.m334a((Class) asSubclass, interfaceC5883g);
                            default:
                                return new C0072h0(interfaceC5883g, (InterfaceC1746r) ((C0093s) asSubclass).f337b);
                        }
                    }
                };
            } else if (i8 == 1) {
                final Class asSubclass2 = SsMediaSource$Factory.class.asSubclass(InterfaceC0038G.class);
                final int i10 = 1;
                interfaceC7622h = new InterfaceC7622h() { // from class: A2.q
                    @Override // p292h6.InterfaceC7622h
                    public final Object get() {
                        switch (i10) {
                            case 0:
                                return C0097u.m334a((Class) asSubclass2, interfaceC5883g);
                            case 1:
                                return C0097u.m334a((Class) asSubclass2, interfaceC5883g);
                            case 2:
                                return C0097u.m334a((Class) asSubclass2, interfaceC5883g);
                            default:
                                return new C0072h0(interfaceC5883g, (InterfaceC1746r) ((C0093s) asSubclass2).f337b);
                        }
                    }
                };
            } else if (i8 != 2) {
                if (i8 == 3) {
                    c0091r = new C0091r(0, RtspMediaSource$Factory.class.asSubclass(InterfaceC0038G.class));
                } else {
                    if (i8 != 4) {
                        throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Unrecognized contentType: "));
                    }
                    final int i11 = 3;
                    c0091r = new InterfaceC7622h() { // from class: A2.q
                        @Override // p292h6.InterfaceC7622h
                        public final Object get() {
                            switch (i11) {
                                case 0:
                                    return C0097u.m334a((Class) this, interfaceC5883g);
                                case 1:
                                    return C0097u.m334a((Class) this, interfaceC5883g);
                                case 2:
                                    return C0097u.m334a((Class) this, interfaceC5883g);
                                default:
                                    return new C0072h0(interfaceC5883g, (InterfaceC1746r) ((C0093s) this).f337b);
                            }
                        }
                    };
                }
                interfaceC7622h2 = c0091r;
                hashMap2.put(Integer.valueOf(i8), interfaceC7622h2);
            } else {
                final Class asSubclass3 = HlsMediaSource$Factory.class.asSubclass(InterfaceC0038G.class);
                final int i12 = 2;
                interfaceC7622h = new InterfaceC7622h() { // from class: A2.q
                    @Override // p292h6.InterfaceC7622h
                    public final Object get() {
                        switch (i12) {
                            case 0:
                                return C0097u.m334a((Class) asSubclass3, interfaceC5883g);
                            case 1:
                                return C0097u.m334a((Class) asSubclass3, interfaceC5883g);
                            case 2:
                                return C0097u.m334a((Class) asSubclass3, interfaceC5883g);
                            default:
                                return new C0072h0(interfaceC5883g, (InterfaceC1746r) ((C0093s) asSubclass3).f337b);
                        }
                    }
                };
            }
            interfaceC7622h2 = interfaceC7622h;
            hashMap2.put(Integer.valueOf(i8), interfaceC7622h2);
        }
        InterfaceC0038G interfaceC0038G2 = (InterfaceC0038G) interfaceC7622h2.get();
        C3317Q2 c3317q2 = (C3317Q2) this.f342g;
        if (c3317q2 != null) {
            interfaceC0038G2.mo83i(c3317q2);
        }
        interfaceC0038G2.mo79e((C5429g) this.f341f);
        interfaceC0038G2.mo80f(this.f336a);
        interfaceC0038G2.mo78b();
        hashMap.put(Integer.valueOf(i8), interfaceC0038G2);
        return interfaceC0038G2;
    }

    public C0093s(InterfaceC1746r interfaceC1746r, C5429g c5429g) {
        this.f337b = interfaceC1746r;
        this.f341f = c5429g;
        this.f338c = new HashMap();
        this.f339d = new HashMap();
        this.f336a = true;
    }
}
