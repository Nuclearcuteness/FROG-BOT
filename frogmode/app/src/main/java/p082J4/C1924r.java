package p082J4;

import com.anilili.data.reminder.ReleaseSyncWorker;
import java.util.List;
import p111M6.AbstractC3097c;

/* renamed from: J4.r */
/* loaded from: classes.dex */
public final class C1924r extends AbstractC3097c {

    /* renamed from: p */
    public Object f6949p;

    /* renamed from: q */
    public List f6950q;

    /* renamed from: r */
    public /* synthetic */ Object f6951r;

    /* renamed from: s */
    public final /* synthetic */ ReleaseSyncWorker f6952s;

    /* renamed from: t */
    public int f6953t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1924r(ReleaseSyncWorker releaseSyncWorker, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f6952s = releaseSyncWorker;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f6951r = obj;
        this.f6953t |= Integer.MIN_VALUE;
        return this.f6952s.mo10806d(this);
    }
}
