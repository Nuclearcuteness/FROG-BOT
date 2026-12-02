package p317k2;

import android.net.Uri;
import java.util.ArrayList;
import p172U1.C4711s;
import p189W0.C5179E;
import p301i6.AbstractC8318Q;
import p308j2.InterfaceC8919h;

/* renamed from: k2.l */
/* loaded from: classes3.dex */
public final class C8983l extends AbstractC8984m {

    /* renamed from: r */
    public final C8981j f37613r;

    /* renamed from: s */
    public final C5179E f37614s;

    public C8983l(C4711s c4711s, AbstractC8318Q abstractC8318Q, C8989r c8989r, ArrayList arrayList) {
        super(c4711s, abstractC8318Q, c8989r, arrayList);
        Uri.parse(((C8973b) abstractC8318Q.get(0)).f37563a);
        long j8 = c8989r.f37633e;
        C8981j c8981j = j8 <= 0 ? null : new C8981j(c8989r.f37632d, j8, null);
        this.f37613r = c8981j;
        this.f37614s = c8981j == null ? new C5179E(19, new C8981j(0L, -1L, null)) : null;
    }

    @Override // p317k2.AbstractC8984m
    /* renamed from: a */
    public final String mo15074a() {
        return null;
    }

    @Override // p317k2.AbstractC8984m
    /* renamed from: b */
    public final InterfaceC8919h mo15075b() {
        return this.f37614s;
    }

    @Override // p317k2.AbstractC8984m
    /* renamed from: d */
    public final C8981j mo15076d() {
        return this.f37613r;
    }
}
