package p009B0;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;
import p070I0.C1660z;
import p095L.C2770w;
import p333m0.AbstractC10102f;
import p350o0.C10333c;

/* renamed from: B0.e */
/* loaded from: classes.dex */
public final class C0288e {

    /* renamed from: a */
    public long f937a;

    /* renamed from: b */
    public final SparseLongArray f938b = new SparseLongArray();

    /* renamed from: c */
    public final SparseBooleanArray f939c = new SparseBooleanArray();

    /* renamed from: d */
    public final ArrayList f940d = new ArrayList();

    /* renamed from: e */
    public int f941e = -1;

    /* renamed from: f */
    public int f942f = -1;

    /* JADX WARN: Removed duplicated region for block: B:50:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ba  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2770w m647a(MotionEvent motionEvent, C1660z c1660z) {
        long j8;
        int i8;
        boolean z8;
        boolean z9;
        long j9;
        long j10;
        long m3592v;
        long m678a;
        long m3582I;
        int toolType;
        int i9;
        int historySize;
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.f938b;
        SparseBooleanArray sparseBooleanArray = this.f939c;
        int i11 = 3;
        if (actionMasked == 3 || actionMasked == 4) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType2 = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType2 != this.f941e || source != this.f942f) {
                this.f941e = toolType2;
                this.f942f = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            j8 = 1;
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j11 = this.f937a;
                this.f937a = j11 + 1;
                sparseLongArray.put(pointerId, j11);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else {
            if (actionMasked2 == 9) {
                int pointerId2 = motionEvent.getPointerId(0);
                if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                    long j12 = this.f937a;
                    j8 = 1;
                    this.f937a = j12 + 1;
                    sparseLongArray.put(pointerId2, j12);
                }
            }
            j8 = 1;
        }
        boolean z10 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z11 = actionMasked == 8;
        if (z10) {
            i8 = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i8 = 1;
        }
        int actionIndex2 = actionMasked != i8 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.f940d;
        arrayList.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i12 = 0;
        while (i12 < pointerCount) {
            boolean z12 = (z10 || i12 == actionIndex2 || (z11 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i12);
            int indexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (indexOfKey >= 0) {
                z9 = z10;
                z8 = z11;
                j9 = sparseLongArray.valueAt(indexOfKey);
            } else {
                z8 = z11;
                long j13 = this.f937a;
                z9 = z10;
                this.f937a = j13 + j8;
                sparseLongArray.put(pointerId3, j13);
                j9 = j13;
            }
            float pressure = motionEvent.getPressure(i12);
            long m16042I = AbstractC10102f.m16042I(motionEvent.getX(i12), motionEvent.getY(i12));
            long m16528a = C10333c.m16528a(0.0f, i11, m16042I);
            if (i12 == 0) {
                m678a = AbstractC10102f.m16042I(motionEvent.getRawX(), motionEvent.getRawY());
                m3582I = c1660z.m3582I(m678a);
            } else if (Build.VERSION.SDK_INT >= 29) {
                m678a = C0290g.f943a.m678a(motionEvent, i12);
                m3582I = c1660z.m3582I(m678a);
            } else {
                j10 = m16042I;
                m3592v = c1660z.m3592v(m16042I);
                toolType = motionEvent.getToolType(i12);
                if (toolType != 0) {
                    if (toolType == 1) {
                        i9 = 1;
                    } else if (toolType == 2) {
                        i9 = 3;
                    } else if (toolType == i11) {
                        i9 = 2;
                    } else if (toolType == 4) {
                        i9 = 4;
                    }
                    ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
                    historySize = motionEvent.getHistorySize();
                    for (i10 = 0; i10 < historySize; i10++) {
                        float historicalX = motionEvent.getHistoricalX(i12, i10);
                        float historicalY = motionEvent.getHistoricalY(i12, i10);
                        if (!Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                            long m16042I2 = AbstractC10102f.m16042I(historicalX, historicalY);
                            arrayList2.add(new C0286c(motionEvent.getHistoricalEventTime(i10), m16042I2, m16042I2));
                        }
                    }
                    arrayList.add(new C0308y(j9, motionEvent.getEventTime(), m3592v, j10, z12, pressure, i9, sparseBooleanArray.get(motionEvent.getPointerId(i12), false), arrayList2, motionEvent.getActionMasked() == 8 ? AbstractC10102f.m16042I(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f) : 0L, m16528a));
                    i12++;
                    z11 = z8;
                    z10 = z9;
                    i11 = 3;
                }
                i9 = 0;
                ArrayList arrayList22 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                while (i10 < historySize) {
                }
                arrayList.add(new C0308y(j9, motionEvent.getEventTime(), m3592v, j10, z12, pressure, i9, sparseBooleanArray.get(motionEvent.getPointerId(i12), false), arrayList22, motionEvent.getActionMasked() == 8 ? AbstractC10102f.m16042I(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f) : 0L, m16528a));
                i12++;
                z11 = z8;
                z10 = z9;
                i11 = 3;
            }
            m3592v = m678a;
            j10 = m3582I;
            toolType = motionEvent.getToolType(i12);
            if (toolType != 0) {
            }
            i9 = 0;
            ArrayList arrayList222 = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            while (i10 < historySize) {
            }
            arrayList.add(new C0308y(j9, motionEvent.getEventTime(), m3592v, j10, z12, pressure, i9, sparseBooleanArray.get(motionEvent.getPointerId(i12), false), arrayList222, motionEvent.getActionMasked() == 8 ? AbstractC10102f.m16042I(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f) : 0L, m16528a));
            i12++;
            z11 = z8;
            z10 = z9;
            i11 = 3;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int keyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i13 = 0;
                while (true) {
                    if (i13 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(keyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i13) == keyAt) {
                        break;
                    }
                    i13++;
                }
            }
        }
        motionEvent.getEventTime();
        return new C2770w(arrayList, 1, motionEvent);
    }
}
