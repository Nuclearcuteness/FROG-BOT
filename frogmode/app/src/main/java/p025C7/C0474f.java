package p025C7;

import java.io.Closeable;
import java.util.ArrayList;
import p016B7.AbstractC0387c;
import p136P7.InterfaceC3575K;
import p195W6.AbstractC5444k;

/* renamed from: C7.f */
/* loaded from: classes3.dex */
public final class C0474f implements Closeable, AutoCloseable {

    /* renamed from: m */
    public final String f1666m;

    /* renamed from: n */
    public final long f1667n;

    /* renamed from: o */
    public final ArrayList f1668o;

    /* renamed from: p */
    public final /* synthetic */ C0476h f1669p;

    public C0474f(C0476h c0476h, String str, long j8, ArrayList arrayList, long[] jArr) {
        AbstractC5444k.m9028h(str, "key");
        AbstractC5444k.m9028h(jArr, "lengths");
        this.f1669p = c0476h;
        this.f1666m = str;
        this.f1667n = j8;
        this.f1668o = arrayList;
    }

    /* renamed from: b */
    public final C0471c m1190b() {
        String str = this.f1666m;
        return this.f1669p.m1200e(this.f1667n, str);
    }

    /* renamed from: c */
    public final InterfaceC3575K m1191c(int i8) {
        return (InterfaceC3575K) this.f1668o.get(i8);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList = this.f1668o;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            AbstractC0387c.m934d((InterfaceC3575K) obj);
        }
    }
}
