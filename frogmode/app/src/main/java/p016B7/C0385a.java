package p016B7;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Map;
import p042E7.C0937j;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p125O4.AbstractC3265D2;
import p125O4.C3389h0;
import p125O4.C3467y0;
import p195W6.AbstractC5444k;
import p225a2.C5889m;
import p225a2.InterfaceC5870E;
import p247c4.C6509r;
import p304j$.util.concurrent.ConcurrentHashMap;
import p368q0.InterfaceC10665i;
import p407v.InterfaceC11409z;
import p449z7.AbstractC12500u;
import p449z7.InterfaceC12499t;

/* renamed from: B7.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C0385a implements InterfaceC12499t, InterfaceC5870E, InterfaceC10665i, InterfaceC11409z {

    /* renamed from: m */
    public final /* synthetic */ int f1310m;

    public /* synthetic */ C0385a(int i8) {
        this.f1310m = i8;
    }

    @Override // p407v.InterfaceC11409z
    /* renamed from: a */
    public float mo926a(float f8) {
        return f8;
    }

    @Override // p449z7.InterfaceC12499t
    /* renamed from: b */
    public AbstractC12500u mo927b(C0937j c0937j) {
        return AbstractC12500u.f52714a;
    }

    @Override // p368q0.InterfaceC10665i
    /* renamed from: c */
    public double mo928c(double d8) {
        double d9;
        switch (this.f1310m) {
            case 3:
                double d10 = d8 < 0.0d ? -d8 : d8;
                if (d10 >= 0.0031308049535603718d) {
                    d10 = Math.pow(d10, 0.4166666666666667d) - 0.05213270142180095d;
                    d9 = 0.9478672985781991d;
                } else {
                    d9 = 0.07739938080495357d;
                }
                return Math.copySign(d10 / d9, d8);
            case 4:
                double d11 = d8 < 0.0d ? -d8 : d8;
                return Math.copySign(d11 >= 0.04045d ? Math.pow((0.9478672985781991d * d11) + 0.05213270142180095d, 2.4d) : d11 * 0.07739938080495357d, d8);
            default:
                return d8;
        }
    }

    /* renamed from: d */
    public ArrayList m929d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            arrayList2.add(((C6509r) obj).m11391a());
        }
        return arrayList2;
    }

    @Override // p225a2.InterfaceC5870E
    /* renamed from: g */
    public /* synthetic */ Uri mo187g(Uri uri) {
        return uri;
    }

    @Override // p225a2.InterfaceC5870E
    /* renamed from: i */
    public C5889m mo189i(C5889m c5889m) {
        Map m5781L;
        AbstractC5444k.m9028h(c5889m, "dataSpec");
        Uri uri = c5889m.f23179a;
        AbstractC5444k.m9027g(uri, "uri");
        String str = (String) C3467y0.f12546h.get(uri.toString());
        String host = uri.getHost();
        String str2 = host != null ? (String) C3467y0.f12547i.get(host) : null;
        ConcurrentHashMap concurrentHashMap = C3467y0.f12545g;
        if (str == null && (str = C3467y0.f12555q) == null && (str = C3467y0.f12556r) == null) {
            str = str2;
        }
        C3389h0 c3389h0 = (C3389h0) concurrentHashMap.get(str);
        if (c3389h0 == null) {
            m5781L = C1119A.f3913m;
        } else {
            String m6085m = c3389h0.m6085m();
            String str3 = C3467y0.f12563y;
            if (str3 == null) {
                AbstractC5444k.m9032l("userAgent");
                throw null;
            }
            m5781L = AbstractC3265D2.m5781L(m6085m, str3, c3389h0.m6081i(), 8);
        }
        return m5781L.isEmpty() ? c5889m : c5889m.m9753e(m5781L);
    }
}
