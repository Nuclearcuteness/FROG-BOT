package p436y3;

import java.util.ArrayList;

/* renamed from: y3.k */
/* loaded from: classes3.dex */
public final class RunnableC12099k implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f51036m;

    /* renamed from: n */
    public final /* synthetic */ C12108t f51037n;

    /* renamed from: o */
    public final /* synthetic */ C12097i f51038o;

    /* renamed from: p */
    public final /* synthetic */ ArrayList f51039p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC12101m f51040q;

    public /* synthetic */ RunnableC12099k(AbstractC12101m abstractC12101m, C12108t c12108t, C12097i c12097i, ArrayList arrayList, int i8) {
        this.f51036m = i8;
        this.f51040q = abstractC12101m;
        this.f51037n = c12108t;
        this.f51038o = c12097i;
        this.f51039p = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f51036m) {
            case 0:
                ArrayList arrayList = this.f51039p;
                this.f51037n.m19333a(this.f51040q, this.f51038o, arrayList);
                break;
            default:
                this.f51037n.m19333a(this.f51040q, this.f51038o, this.f51039p);
                break;
        }
    }
}
