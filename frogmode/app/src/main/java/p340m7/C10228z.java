package p340m7;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p195W6.AbstractC5444k;
import p293h7.AbstractRunnableC7666X;
import p293h7.C7667Y;

/* renamed from: m7.z */
/* loaded from: classes.dex */
public class C10228z {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f43620b = AtomicIntegerFieldUpdater.newUpdater(C10228z.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a */
    public AbstractRunnableC7666X[] f43621a;

    /* renamed from: a */
    public final void m16337a(AbstractRunnableC7666X abstractRunnableC7666X) {
        abstractRunnableC7666X.m13274e((C7667Y) this);
        AbstractRunnableC7666X[] abstractRunnableC7666XArr = this.f43621a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f43620b;
        if (abstractRunnableC7666XArr == null) {
            abstractRunnableC7666XArr = new AbstractRunnableC7666X[4];
            this.f43621a = abstractRunnableC7666XArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= abstractRunnableC7666XArr.length) {
            Object[] copyOf = Arrays.copyOf(abstractRunnableC7666XArr, atomicIntegerFieldUpdater.get(this) * 2);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            abstractRunnableC7666XArr = (AbstractRunnableC7666X[]) copyOf;
            this.f43621a = abstractRunnableC7666XArr;
        }
        int i8 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i8 + 1);
        abstractRunnableC7666XArr[i8] = abstractRunnableC7666X;
        abstractRunnableC7666X.f31488n = i8;
        m16341e(i8);
    }

    /* renamed from: b */
    public final AbstractRunnableC7666X m16338b() {
        AbstractRunnableC7666X abstractRunnableC7666X;
        synchronized (this) {
            AbstractRunnableC7666X[] abstractRunnableC7666XArr = this.f43621a;
            abstractRunnableC7666X = abstractRunnableC7666XArr != null ? abstractRunnableC7666XArr[0] : null;
        }
        return abstractRunnableC7666X;
    }

    /* renamed from: c */
    public final void m16339c(AbstractRunnableC7666X abstractRunnableC7666X) {
        synchronized (this) {
            if (abstractRunnableC7666X.m13272b() != null) {
                m16340d(abstractRunnableC7666X.f31488n);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        if (r6.compareTo(r7) < 0) goto L18;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractRunnableC7666X m16340d(int i8) {
        Object[] objArr = this.f43621a;
        AbstractC5444k.m9025e(objArr);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f43620b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i8 < atomicIntegerFieldUpdater.get(this)) {
            m16342f(i8, atomicIntegerFieldUpdater.get(this));
            int i9 = (i8 - 1) / 2;
            if (i8 > 0) {
                AbstractRunnableC7666X abstractRunnableC7666X = objArr[i8];
                AbstractC5444k.m9025e(abstractRunnableC7666X);
                Object obj = objArr[i9];
                AbstractC5444k.m9025e(obj);
                if (abstractRunnableC7666X.compareTo(obj) < 0) {
                    m16342f(i8, i9);
                    m16341e(i9);
                }
            }
            while (true) {
                int i10 = i8 * 2;
                int i11 = i10 + 1;
                if (i11 >= atomicIntegerFieldUpdater.get(this)) {
                    break;
                }
                Object[] objArr2 = this.f43621a;
                AbstractC5444k.m9025e(objArr2);
                int i12 = i10 + 2;
                if (i12 < atomicIntegerFieldUpdater.get(this)) {
                    Comparable comparable = objArr2[i12];
                    AbstractC5444k.m9025e(comparable);
                    Object obj2 = objArr2[i11];
                    AbstractC5444k.m9025e(obj2);
                }
                i12 = i11;
                Comparable comparable2 = objArr2[i8];
                AbstractC5444k.m9025e(comparable2);
                Comparable comparable3 = objArr2[i12];
                AbstractC5444k.m9025e(comparable3);
                if (comparable2.compareTo(comparable3) <= 0) {
                    break;
                }
                m16342f(i8, i12);
                i8 = i12;
            }
        }
        AbstractRunnableC7666X abstractRunnableC7666X2 = objArr[atomicIntegerFieldUpdater.get(this)];
        AbstractC5444k.m9025e(abstractRunnableC7666X2);
        abstractRunnableC7666X2.m13274e(null);
        abstractRunnableC7666X2.f31488n = -1;
        objArr[atomicIntegerFieldUpdater.get(this)] = null;
        return abstractRunnableC7666X2;
    }

    /* renamed from: e */
    public final void m16341e(int i8) {
        while (i8 > 0) {
            AbstractRunnableC7666X[] abstractRunnableC7666XArr = this.f43621a;
            AbstractC5444k.m9025e(abstractRunnableC7666XArr);
            int i9 = (i8 - 1) / 2;
            AbstractRunnableC7666X abstractRunnableC7666X = abstractRunnableC7666XArr[i9];
            AbstractC5444k.m9025e(abstractRunnableC7666X);
            AbstractRunnableC7666X abstractRunnableC7666X2 = abstractRunnableC7666XArr[i8];
            AbstractC5444k.m9025e(abstractRunnableC7666X2);
            if (abstractRunnableC7666X.compareTo(abstractRunnableC7666X2) <= 0) {
                return;
            }
            m16342f(i8, i9);
            i8 = i9;
        }
    }

    /* renamed from: f */
    public final void m16342f(int i8, int i9) {
        AbstractRunnableC7666X[] abstractRunnableC7666XArr = this.f43621a;
        AbstractC5444k.m9025e(abstractRunnableC7666XArr);
        AbstractRunnableC7666X abstractRunnableC7666X = abstractRunnableC7666XArr[i9];
        AbstractC5444k.m9025e(abstractRunnableC7666X);
        AbstractRunnableC7666X abstractRunnableC7666X2 = abstractRunnableC7666XArr[i8];
        AbstractC5444k.m9025e(abstractRunnableC7666X2);
        abstractRunnableC7666XArr[i8] = abstractRunnableC7666X;
        abstractRunnableC7666XArr[i9] = abstractRunnableC7666X2;
        abstractRunnableC7666X.f31488n = i8;
        abstractRunnableC7666X2.f31488n = i9;
    }
}
