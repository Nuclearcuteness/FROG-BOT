package p038E3;

/* renamed from: E3.T */
/* loaded from: classes3.dex */
public final class C0758T {

    /* renamed from: a */
    public int f2639a;

    /* renamed from: b */
    public int f2640b;

    /* renamed from: c */
    public int f2641c;

    /* renamed from: d */
    public int f2642d;

    /* renamed from: e */
    public boolean f2643e;

    /* renamed from: f */
    public boolean f2644f;

    /* renamed from: g */
    public boolean f2645g;

    /* renamed from: h */
    public boolean f2646h;

    /* renamed from: i */
    public boolean f2647i;

    /* renamed from: j */
    public boolean f2648j;

    /* renamed from: k */
    public int f2649k;

    /* renamed from: l */
    public long f2650l;

    /* renamed from: m */
    public int f2651m;

    /* renamed from: a */
    public final void m1705a(int i8) {
        if ((this.f2641c & i8) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i8) + " but it is " + Integer.toBinaryString(this.f2641c));
    }

    /* renamed from: b */
    public final int m1706b() {
        return this.f2644f ? this.f2639a - this.f2640b : this.f2642d;
    }

    public final String toString() {
        return "State{mTargetPosition=-1, mData=null, mItemCount=" + this.f2642d + ", mIsMeasuring=" + this.f2646h + ", mPreviousLayoutItemCount=" + this.f2639a + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f2640b + ", mStructureChanged=" + this.f2643e + ", mInPreLayout=" + this.f2644f + ", mRunSimpleAnimations=" + this.f2647i + ", mRunPredictiveAnimations=" + this.f2648j + '}';
    }
}
