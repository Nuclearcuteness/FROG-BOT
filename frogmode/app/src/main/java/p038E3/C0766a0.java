package p038E3;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Arrays;

/* renamed from: E3.a0 */
/* loaded from: classes3.dex */
public final class C0766a0 {

    /* renamed from: a */
    public int f2685a;

    /* renamed from: b */
    public int f2686b;

    /* renamed from: c */
    public boolean f2687c;

    /* renamed from: d */
    public boolean f2688d;

    /* renamed from: e */
    public boolean f2689e;

    /* renamed from: f */
    public int[] f2690f;

    /* renamed from: g */
    public final /* synthetic */ StaggeredGridLayoutManager f2691g;

    public C0766a0(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f2691g = staggeredGridLayoutManager;
        m1732a();
    }

    /* renamed from: a */
    public final void m1732a() {
        this.f2685a = -1;
        this.f2686b = Integer.MIN_VALUE;
        this.f2687c = false;
        this.f2688d = false;
        this.f2689e = false;
        int[] iArr = this.f2690f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
