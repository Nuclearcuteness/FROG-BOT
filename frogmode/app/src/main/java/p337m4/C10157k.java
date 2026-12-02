package p337m4;

import android.content.Context;
import java.util.ArrayList;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p281g4.C7486c;
import p380r4.AbstractC10782i;
import p380r4.C10781h;
import p380r4.C10783j;
import p389s4.C10886h;

/* renamed from: m4.k */
/* loaded from: classes.dex */
public final class C10157k {

    /* renamed from: a */
    public final C10781h f43487a;

    /* renamed from: b */
    public final ArrayList f43488b;

    /* renamed from: c */
    public final int f43489c;

    /* renamed from: d */
    public final C10781h f43490d;

    /* renamed from: e */
    public final C10886h f43491e;

    /* renamed from: f */
    public final C7486c f43492f;

    /* renamed from: g */
    public final boolean f43493g;

    public C10157k(C10781h c10781h, ArrayList arrayList, int i8, C10781h c10781h2, C10886h c10886h, C7486c c7486c, boolean z8) {
        this.f43487a = c10781h;
        this.f43488b = arrayList;
        this.f43489c = i8;
        this.f43490d = c10781h2;
        this.f43491e = c10886h;
        this.f43492f = c7486c;
        this.f43493g = z8;
    }

    /* renamed from: a */
    public final void m16259a(C10781h c10781h, C10155i c10155i) {
        Context context = c10781h.f45905a;
        C10781h c10781h2 = this.f43487a;
        if (context != c10781h2.f45905a) {
            throw new IllegalStateException(("Interceptor '" + c10155i + "' cannot modify the request's context.").toString());
        }
        if (c10781h.f45906b == C10783j.f45931a) {
            throw new IllegalStateException(("Interceptor '" + c10155i + "' cannot set the request's data to null.").toString());
        }
        if (c10781h.f45907c != c10781h2.f45907c) {
            throw new IllegalStateException(("Interceptor '" + c10155i + "' cannot modify the request's target.").toString());
        }
        if (c10781h.f45927w != c10781h2.f45927w) {
            throw new IllegalStateException(("Interceptor '" + c10155i + "' cannot modify the request's lifecycle.").toString());
        }
        if (c10781h.f45928x == c10781h2.f45928x) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + c10155i + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16260b(C10781h c10781h, AbstractC3097c abstractC3097c) {
        C10156j c10156j;
        int i8;
        C10157k c10157k;
        C10155i c10155i;
        if (abstractC3097c instanceof C10156j) {
            c10156j = (C10156j) abstractC3097c;
            int i9 = c10156j.f43486t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c10156j.f43486t = i9 - Integer.MIN_VALUE;
                Object obj = c10156j.f43484r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c10156j.f43486t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    ArrayList arrayList = this.f43488b;
                    int i10 = this.f43489c;
                    if (i10 > 0) {
                        m16259a(c10781h, (C10155i) arrayList.get(i10 - 1));
                    }
                    C10155i c10155i2 = (C10155i) arrayList.get(i10);
                    C10157k c10157k2 = new C10157k(this.f43487a, arrayList, i10 + 1, c10781h, this.f43491e, this.f43492f, this.f43493g);
                    c10156j.f43482p = this;
                    c10156j.f43483q = c10155i2;
                    c10156j.f43486t = 1;
                    obj = c10155i2.m16258d(c10157k2, c10156j);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    c10157k = this;
                    c10155i = c10155i2;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c10155i = c10156j.f43483q;
                    c10157k = c10156j.f43482p;
                    AbstractC4759u.m7881Y(obj);
                }
                AbstractC10782i abstractC10782i = (AbstractC10782i) obj;
                c10157k.m16259a(abstractC10782i.mo17336b(), c10155i);
                return abstractC10782i;
            }
        }
        c10156j = new C10156j(this, abstractC3097c);
        Object obj2 = c10156j.f43484r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c10156j.f43486t;
        if (i8 != 0) {
        }
        AbstractC10782i abstractC10782i2 = (AbstractC10782i) obj2;
        c10157k.m16259a(abstractC10782i2.mo17336b(), c10155i);
        return abstractC10782i2;
    }
}
