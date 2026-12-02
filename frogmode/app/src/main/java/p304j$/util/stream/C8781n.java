package p304j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleFunction;
import java.util.function.IntBinaryOperator;
import java.util.function.IntFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import org.chromium.net.UrlRequest;
import p304j$.util.C8573g;
import p304j$.util.C8574h;
import p304j$.util.C8577k;
import p304j$.util.C8578l;
import p304j$.util.C8579m;
import p304j$.util.Optional;
import p304j$.util.function.BiConsumer$CC;
import p304j$.util.function.Predicate$CC;
import p442z0.AbstractC12295c;

/* renamed from: j$.util.stream.n */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8781n implements Supplier, ObjDoubleConsumer, BiConsumer, DoubleFunction, ToDoubleFunction, IntFunction, DoubleBinaryOperator, Predicate, ToIntFunction, IntBinaryOperator, ObjIntConsumer {

    /* renamed from: a */
    public final /* synthetic */ int f36887a;

    public /* synthetic */ C8781n(int i8) {
        this.f36887a = i8;
    }

    public /* synthetic */ Predicate and(Predicate predicate) {
        switch (this.f36887a) {
        }
        return Predicate$CC.$default$and(this, predicate);
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.f36887a) {
        }
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }

    @Override // java.util.function.DoubleFunction
    public Object apply(double d8) {
        return Double.valueOf(d8);
    }

    @Override // java.util.function.DoubleBinaryOperator
    public double applyAsDouble(double d8, double d9) {
        return Math.max(d8, d9);
    }

    @Override // java.util.function.IntBinaryOperator
    public int applyAsInt(int i8, int i9) {
        switch (this.f36887a) {
            case 23:
                return Math.min(i8, i9);
            case 26:
                return i8 + i9;
            default:
                return Math.max(i8, i9);
        }
    }

    public /* synthetic */ Predicate negate() {
        switch (this.f36887a) {
        }
        return Predicate$CC.$default$negate(this);
    }

    /* renamed from: or */
    public /* synthetic */ Predicate m14613or(Predicate predicate) {
        switch (this.f36887a) {
        }
        return Predicate$CC.$default$or(this, predicate);
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        switch (this.f36887a) {
            case 11:
                return ((C8577k) obj).f36556a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
            default:
                return ((Optional) obj).f36406a != null;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return ((C8578l) obj).f36559a;
            case AbstractC12295c.f51960e /* 15 */:
                return ((C8579m) obj).f36562a;
        }
    }

    @Override // java.util.function.ToDoubleFunction
    public double applyAsDouble(Object obj) {
        return ((Double) obj).doubleValue();
    }

    @Override // java.util.function.ObjDoubleConsumer
    public void accept(Object obj, double d8) {
        switch (this.f36887a) {
            case 1:
                double[] dArr = (double[]) obj;
                dArr[2] = dArr[2] + 1.0d;
                Collectors.m14489a(dArr, d8);
                dArr[3] = dArr[3] + d8;
                break;
            case 2:
            default:
                double[] dArr2 = (double[]) obj;
                Collectors.m14489a(dArr2, d8);
                dArr2[2] = dArr2[2] + d8;
                break;
            case 3:
                ((C8573g) obj).accept(d8);
                break;
        }
    }

    @Override // java.util.function.ToIntFunction
    public int applyAsInt(Object obj) {
        return ((Integer) obj).intValue();
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.f36887a) {
            case 0:
                return new double[4];
            case 9:
                return new double[3];
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return new C8601D();
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return new C8606E();
            case 16:
                return new C8611F();
            case 18:
                return new C8616G();
            default:
                return new long[2];
        }
    }

    @Override // java.util.function.ObjIntConsumer
    public void accept(Object obj, int i8) {
        switch (this.f36887a) {
            case 24:
                ((C8574h) obj).accept(i8);
                break;
            default:
                long[] jArr = (long[]) obj;
                jArr[0] = jArr[0] + 1;
                jArr[1] = jArr[1] + i8;
                break;
        }
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.f36887a) {
            case 2:
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                Collectors.m14489a(dArr, dArr2[0]);
                Collectors.m14489a(dArr, dArr2[1]);
                dArr[2] = dArr[2] + dArr2[2];
                dArr[3] = dArr[3] + dArr2[3];
                break;
            case 3:
            default:
                ((C8574h) obj).m14461b((C8574h) obj2);
                break;
            case 4:
                ((C8573g) obj).m14459b((C8573g) obj2);
                break;
        }
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i8) {
        switch (this.f36887a) {
            case 7:
                return new Double[i8];
            case 19:
                return new Object[i8];
            case 20:
                return new Integer[i8];
            default:
                return Integer.valueOf(i8);
        }
    }
}
