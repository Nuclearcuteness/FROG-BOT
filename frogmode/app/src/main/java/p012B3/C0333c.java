package p012B3;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.PriorityQueue;
import p334m1.AbstractC10109a;

/* renamed from: B3.c */
/* loaded from: classes3.dex */
public final class C0333c {

    /* renamed from: f */
    public static final C0331a f1100f = new C0331a(0);

    /* renamed from: a */
    public final int[] f1101a;

    /* renamed from: b */
    public final int[] f1102b;

    /* renamed from: c */
    public final ArrayList f1103c;

    /* renamed from: d */
    public final C0334d[] f1104d;

    /* renamed from: e */
    public final float[] f1105e = new float[3];

    public C0333c(int[] iArr, int i8, C0334d[] c0334dArr) {
        C0332b c0332b;
        int i9 = 1;
        this.f1104d = c0334dArr;
        int[] iArr2 = new int[32768];
        this.f1102b = iArr2;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            int i11 = iArr[i10];
            int m845b = m845b(Color.blue(i11), 8, 5) | (m845b(Color.red(i11), 8, 5) << 10) | (m845b(Color.green(i11), 8, 5) << 5);
            iArr[i10] = m845b;
            iArr2[m845b] = iArr2[m845b] + 1;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < 32768; i13++) {
            if (iArr2[i13] > 0) {
                int rgb = Color.rgb(m845b((i13 >> 10) & 31, 5, 8), m845b((i13 >> 5) & 31, 5, 8), m845b(i13 & 31, 5, 8));
                ThreadLocal threadLocal = AbstractC10109a.f43288a;
                int red = Color.red(rgb);
                int green = Color.green(rgb);
                int blue = Color.blue(rgb);
                float[] fArr = this.f1105e;
                AbstractC10109a.m16162a(red, green, blue, fArr);
                if (m846c(fArr)) {
                    iArr2[i13] = 0;
                }
            }
            if (iArr2[i13] > 0) {
                i12++;
            }
        }
        int[] iArr3 = new int[i12];
        this.f1101a = iArr3;
        int i14 = 0;
        for (int i15 = 0; i15 < 32768; i15++) {
            if (iArr2[i15] > 0) {
                iArr3[i14] = i15;
                i14++;
            }
        }
        if (i12 <= i8) {
            this.f1103c = new ArrayList();
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = iArr3[i16];
                this.f1103c.add(new C0336f(Color.rgb(m845b((i17 >> 10) & 31, 5, 8), m845b((i17 >> 5) & 31, 5, 8), m845b(i17 & 31, 5, 8)), iArr2[i17]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i8, f1100f);
        priorityQueue.offer(new C0332b(this, 0, this.f1101a.length - 1));
        while (priorityQueue.size() < i8 && (c0332b = (C0332b) priorityQueue.poll()) != null) {
            int i18 = c0332b.f1091b;
            int i19 = c0332b.f1090a;
            if ((i18 + 1) - i19 <= i9) {
                break;
            }
            if ((i18 + 1) - i19 <= i9) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int i20 = c0332b.f1094e - c0332b.f1093d;
            int i21 = c0332b.f1096g - c0332b.f1095f;
            int i22 = c0332b.f1098i - c0332b.f1097h;
            int i23 = (i20 < i21 || i20 < i22) ? (i21 < i20 || i21 < i22) ? -1 : -2 : -3;
            C0333c c0333c = c0332b.f1099j;
            int[] iArr4 = c0333c.f1101a;
            m844a(i23, i19, i18, iArr4);
            Arrays.sort(iArr4, i19, c0332b.f1091b + i9);
            m844a(i23, i19, c0332b.f1091b, iArr4);
            int i24 = c0332b.f1092c / 2;
            int i25 = i19;
            int i26 = 0;
            while (true) {
                int i27 = c0332b.f1091b;
                if (i25 <= i27) {
                    i26 += c0333c.f1102b[iArr4[i25]];
                    if (i26 >= i24) {
                        i19 = Math.min(i27 - 1, i25);
                        break;
                    }
                    i25++;
                }
            }
            C0332b c0332b2 = new C0332b(c0333c, i19 + 1, c0332b.f1091b);
            c0332b.f1091b = i19;
            c0332b.m842a();
            priorityQueue.offer(c0332b2);
            priorityQueue.offer(c0332b);
            i9 = 1;
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            C0332b c0332b3 = (C0332b) it.next();
            C0333c c0333c2 = c0332b3.f1099j;
            int[] iArr5 = c0333c2.f1101a;
            int i28 = 0;
            int i29 = 0;
            int i30 = 0;
            int i31 = 0;
            for (int i32 = c0332b3.f1090a; i32 <= c0332b3.f1091b; i32++) {
                int i33 = iArr5[i32];
                int i34 = c0333c2.f1102b[i33];
                i29 += i34;
                i28 = (((i33 >> 10) & 31) * i34) + i28;
                i30 = (((i33 >> 5) & 31) * i34) + i30;
                i31 += i34 * (i33 & 31);
            }
            float f8 = i29;
            C0336f c0336f = new C0336f(Color.rgb(m845b(Math.round(i28 / f8), 5, 8), m845b(Math.round(i30 / f8), 5, 8), m845b(Math.round(i31 / f8), 5, 8)), i29);
            if (!m846c(c0336f.m850b())) {
                arrayList.add(c0336f);
            }
        }
        this.f1103c = arrayList;
    }

    /* renamed from: a */
    public static void m844a(int i8, int i9, int i10, int[] iArr) {
        if (i8 == -2) {
            while (i9 <= i10) {
                int i11 = iArr[i9];
                iArr[i9] = (i11 & 31) | (((i11 >> 5) & 31) << 10) | (((i11 >> 10) & 31) << 5);
                i9++;
            }
            return;
        }
        if (i8 != -1) {
            return;
        }
        while (i9 <= i10) {
            int i12 = iArr[i9];
            iArr[i9] = ((i12 >> 10) & 31) | ((i12 & 31) << 10) | (((i12 >> 5) & 31) << 5);
            i9++;
        }
    }

    /* renamed from: b */
    public static int m845b(int i8, int i9, int i10) {
        return (i10 > i9 ? i8 << (i10 - i9) : i8 >> (i9 - i10)) & ((1 << i10) - 1);
    }

    /* renamed from: c */
    public final boolean m846c(float[] fArr) {
        C0334d[] c0334dArr = this.f1104d;
        if (c0334dArr != null && c0334dArr.length > 0) {
            for (C0334d c0334d : c0334dArr) {
                c0334d.getClass();
                float f8 = fArr[2];
                if (f8 < 0.95f && f8 > 0.05f) {
                    float f9 = fArr[0];
                    if (f9 < 10.0f || f9 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
