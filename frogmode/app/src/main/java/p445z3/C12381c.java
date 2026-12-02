package p445z3;

import android.app.Activity;
import android.content.Context;
import java.util.Iterator;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;

@InterfaceC12376Q("activity")
/* renamed from: z3.c */
/* loaded from: classes.dex */
public class C12381c extends AbstractC12377S {

    /* renamed from: c */
    public final Activity f52271c;

    public C12381c(Context context) {
        Object obj;
        AbstractC5444k.m9028h(context, "context");
        Iterator it = AbstractC6904o.m12207t0(context, C12380b.f52267o).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Context) obj) instanceof Activity) {
                    break;
                }
            }
        }
        this.f52271c = (Activity) obj;
    }

    @Override // p445z3.AbstractC12377S
    /* renamed from: a */
    public final AbstractC12403y mo361a() {
        return new C12379a(this);
    }

    @Override // p445z3.AbstractC12377S
    /* renamed from: c */
    public final AbstractC12403y mo19617c(AbstractC12403y abstractC12403y) {
        throw new IllegalStateException(AbstractC0203L.m514o(new StringBuilder("Destination "), ((C12379a) abstractC12403y).f52360r, " does not have an Intent set.").toString());
    }

    @Override // p445z3.AbstractC12377S
    /* renamed from: f */
    public final boolean mo19618f() {
        Activity activity = this.f52271c;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
