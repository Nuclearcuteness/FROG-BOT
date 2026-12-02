package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.Predicate;
import p304j$.util.Spliterator;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.Y3 */
/* loaded from: classes2.dex */
public final class C8709Y3 extends AbstractC8714Z3 implements Consumer {

    /* renamed from: e */
    public final Predicate f36784e;

    /* renamed from: f */
    public Object f36785f;

    /* renamed from: g */
    public final /* synthetic */ int f36786g;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8709Y3(Spliterator spliterator, Predicate predicate, int i8) {
        super(spliterator);
        this.f36786g = i8;
        this.f36784e = predicate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8709Y3(Spliterator spliterator, C8709Y3 c8709y3, int i8) {
        super(spliterator, c8709y3);
        this.f36786g = i8;
        this.f36784e = c8709y3.f36784e;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f36791d = (this.f36791d + 1) & 63;
        this.f36785f = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0059, code lost:
    
        if (r0 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        r6.f36789b.set(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0060, code lost:
    
        r7.accept(r6.f36785f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return r2;
     */
    @Override // p304j$.util.Spliterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean tryAdvance(Consumer consumer) {
        boolean tryAdvance;
        boolean z8;
        switch (this.f36786g) {
            case 0:
                boolean z9 = this.f36790c;
                Spliterator spliterator = this.f36788a;
                if (z9) {
                    boolean z10 = false;
                    this.f36790c = false;
                    while (true) {
                        tryAdvance = spliterator.tryAdvance(this);
                        if (tryAdvance && m14562b() && this.f36784e.test(this.f36785f)) {
                            z10 = true;
                        }
                    }
                    return tryAdvance;
                }
                return spliterator.tryAdvance(consumer);
            default:
                if (this.f36790c && m14562b() && this.f36788a.tryAdvance(this)) {
                    z8 = this.f36784e.test(this.f36785f);
                    if (z8) {
                        consumer.accept(this.f36785f);
                        return true;
                    }
                } else {
                    z8 = true;
                }
                this.f36790c = false;
                if (!z8) {
                    this.f36789b.set(true);
                }
                return false;
        }
    }

    @Override // p304j$.util.stream.AbstractC8714Z3, p304j$.util.Spliterator
    public Spliterator trySplit() {
        switch (this.f36786g) {
            case 1:
                if (!this.f36789b.get()) {
                    break;
                }
                break;
        }
        return super.trySplit();
    }

    @Override // p304j$.util.stream.AbstractC8714Z3
    /* renamed from: c */
    public final Spliterator mo14546c(Spliterator spliterator) {
        switch (this.f36786g) {
            case 0:
                return new C8709Y3(spliterator, this, 0);
            default:
                return new C8709Y3(spliterator, this, 1);
        }
    }
}
