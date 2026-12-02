package p082J4;

import com.anilili.data.reminder.AiringPollWorker;
import java.util.List;
import p111M6.AbstractC3097c;

/* renamed from: J4.b */
/* loaded from: classes3.dex */
public final class C1908b extends AbstractC3097c {

    /* renamed from: p */
    public List f6883p;

    /* renamed from: q */
    public int f6884q;

    /* renamed from: r */
    public /* synthetic */ Object f6885r;

    /* renamed from: s */
    public final /* synthetic */ AiringPollWorker f6886s;

    /* renamed from: t */
    public int f6887t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1908b(AiringPollWorker airingPollWorker, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f6886s = airingPollWorker;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f6885r = obj;
        this.f6887t |= Integer.MIN_VALUE;
        return this.f6886s.mo10806d(this);
    }
}
