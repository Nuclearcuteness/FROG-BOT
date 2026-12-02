package p230a7;

import java.util.Random;
import p195W6.AbstractC5444k;
import p221Z6.AbstractC5848a;
import p304j$.util.concurrent.ThreadLocalRandom;

/* renamed from: a7.a */
/* loaded from: classes.dex */
public final class C6027a extends AbstractC5848a {
    @Override // p221Z6.AbstractC5851d
    /* renamed from: d */
    public final int mo9637d(int i8, int i9) {
        return ThreadLocalRandom.current().nextInt(i8, i9);
    }

    @Override // p221Z6.AbstractC5848a
    /* renamed from: e */
    public final Random mo9636e() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        AbstractC5444k.m9027g(current, "current(...)");
        return current;
    }
}
