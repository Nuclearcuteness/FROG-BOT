package p038E3;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: E3.j */
/* loaded from: classes3.dex */
public final class C0781j extends AbstractC0750K {

    /* renamed from: a */
    public final /* synthetic */ C0784m f2768a;

    public C0781j(C0784m c0784m) {
        this.f2768a = c0784m;
    }

    @Override // p038E3.AbstractC0750K
    /* renamed from: a */
    public final void mo1690a(RecyclerView recyclerView) {
        int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        C0784m c0784m = this.f2768a;
        int computeVerticalScrollRange = c0784m.f2794s.computeVerticalScrollRange();
        int i8 = c0784m.f2793r;
        int i9 = computeVerticalScrollRange - i8;
        int i10 = c0784m.f2776a;
        c0784m.f2795t = i9 > 0 && i8 >= i10;
        int computeHorizontalScrollRange = c0784m.f2794s.computeHorizontalScrollRange();
        int i11 = c0784m.f2792q;
        boolean z8 = computeHorizontalScrollRange - i11 > 0 && i11 >= i10;
        c0784m.f2796u = z8;
        boolean z9 = c0784m.f2795t;
        if (!z9 && !z8) {
            if (c0784m.f2797v != 0) {
                c0784m.m1787d(0);
                return;
            }
            return;
        }
        if (z9) {
            float f8 = i8;
            c0784m.f2787l = (int) ((((f8 / 2.0f) + computeVerticalScrollOffset) * f8) / computeVerticalScrollRange);
            c0784m.f2786k = Math.min(i8, (i8 * i8) / computeVerticalScrollRange);
        }
        if (c0784m.f2796u) {
            float f9 = computeHorizontalScrollOffset;
            float f10 = i11;
            c0784m.f2790o = (int) ((((f10 / 2.0f) + f9) * f10) / computeHorizontalScrollRange);
            c0784m.f2789n = Math.min(i11, (i11 * i11) / computeHorizontalScrollRange);
        }
        int i12 = c0784m.f2797v;
        if (i12 == 0 || i12 == 1) {
            c0784m.m1787d(1);
        }
    }
}
