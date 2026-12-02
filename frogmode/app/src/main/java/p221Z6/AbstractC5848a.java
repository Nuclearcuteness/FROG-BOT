package p221Z6;

import java.util.Random;
import p153R7.AbstractC4002a;

/* renamed from: Z6.a */
/* loaded from: classes.dex */
public abstract class AbstractC5848a extends AbstractC5851d {
    @Override // p221Z6.AbstractC5851d
    /* renamed from: a */
    public final int mo9633a(int i8) {
        return AbstractC4002a.m7158I(mo9636e().nextInt(), i8);
    }

    @Override // p221Z6.AbstractC5851d
    /* renamed from: b */
    public final int mo9634b() {
        return mo9636e().nextInt();
    }

    @Override // p221Z6.AbstractC5851d
    /* renamed from: c */
    public final int mo9635c(int i8) {
        return mo9636e().nextInt(i8);
    }

    /* renamed from: e */
    public abstract Random mo9636e();
}
