package p174U3;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p008B.AbstractC0203L;
import p013B4.C0339a;
import p047F3.ExecutorC1083v;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p166T3.AbstractC4497M;
import p166T3.C4486B;
import p166T3.C4521v;
import p195W6.AbstractC5444k;

/* renamed from: U3.p */
/* loaded from: classes.dex */
public final class C4754p extends AbstractC3489c {

    /* renamed from: m */
    public static final String f18803m = C4521v.m7576g("WorkContinuationImpl");

    /* renamed from: e */
    public final C4757s f18804e;

    /* renamed from: f */
    public final String f18805f;

    /* renamed from: g */
    public final int f18806g;

    /* renamed from: h */
    public final List f18807h;

    /* renamed from: i */
    public final ArrayList f18808i;

    /* renamed from: j */
    public final ArrayList f18809j = new ArrayList();

    /* renamed from: k */
    public boolean f18810k;

    /* renamed from: l */
    public C4486B f18811l;

    public C4754p(C4757s c4757s, String str, int i8, List list) {
        this.f18804e = c4757s;
        this.f18805f = str;
        this.f18806g = i8;
        this.f18807h = list;
        this.f18808i = new ArrayList(list.size());
        for (int i9 = 0; i9 < list.size(); i9++) {
            if (i8 == 1 && ((AbstractC4497M) list.get(i9)).f17413b.f26294u != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String uuid = ((AbstractC4497M) list.get(i9)).f17412a.toString();
            AbstractC5444k.m9027g(uuid, "id.toString()");
            this.f18808i.add(uuid);
            this.f18809j.add(uuid);
        }
    }

    /* renamed from: u0 */
    public static HashSet m7846u0(C4754p c4754p) {
        HashSet hashSet = new HashSet();
        c4754p.getClass();
        return hashSet;
    }

    /* renamed from: t0 */
    public final C4486B m7847t0() {
        if (this.f18810k) {
            C4521v.m7575e().m7582h(f18803m, "Already enqueued work ids (" + TextUtils.join(", ", this.f18808i) + ")");
        } else {
            C4757s c4757s = this.f18804e;
            this.f18811l = AbstractC3488b.m6376Q(c4757s.f18819b.f17430m, "EnqueueRunnable_".concat(AbstractC0203L.m496A(this.f18806g)), (ExecutorC1083v) c4757s.f18821d.f26249a, new C0339a(6, this));
        }
        return this.f18811l;
    }
}
