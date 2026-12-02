package p012B3;

import android.graphics.Bitmap;
import android.media.VolumeProvider;
import android.os.Build;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import p138Q1.C3649d;
import p138Q1.C3650e;
import p335m2.C10127h;

/* renamed from: B3.e */
/* loaded from: classes3.dex */
public final class C0335e {

    /* renamed from: a */
    public int f1106a;

    /* renamed from: b */
    public final int f1107b;

    /* renamed from: c */
    public int f1108c;

    /* renamed from: d */
    public final Object f1109d;

    /* renamed from: e */
    public Object f1110e;

    /* renamed from: f */
    public final Object f1111f;

    public C0335e(C10127h c10127h, int i8, int i9, int i10, String str) {
        this.f1111f = c10127h;
        this.f1106a = i8;
        this.f1107b = i9;
        this.f1108c = i10;
        this.f1109d = str;
    }

    /* renamed from: a */
    public C0337g m847a() {
        int max;
        int i8;
        Bitmap bitmap = (Bitmap) this.f1109d;
        if (bitmap == null) {
            throw new AssertionError();
        }
        int i9 = this.f1107b;
        double d8 = -1.0d;
        if (i9 > 0) {
            int height = bitmap.getHeight() * bitmap.getWidth();
            if (height > i9) {
                d8 = Math.sqrt(i9 / height);
            }
        } else {
            int i10 = this.f1108c;
            if (i10 > 0 && (max = Math.max(bitmap.getWidth(), bitmap.getHeight())) > i10) {
                d8 = i10 / max;
            }
        }
        Bitmap createScaledBitmap = d8 <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * d8), (int) Math.ceil(bitmap.getHeight() * d8), false);
        int width = createScaledBitmap.getWidth();
        int height2 = createScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        createScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        int i11 = this.f1106a;
        ArrayList arrayList = (ArrayList) this.f1111f;
        C0333c c0333c = new C0333c(iArr, i11, arrayList.isEmpty() ? null : (C0334d[]) arrayList.toArray(new C0334d[arrayList.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList2 = c0333c.f1103c;
        ArrayList arrayList3 = (ArrayList) this.f1110e;
        C0337g c0337g = new C0337g(arrayList2, arrayList3);
        int size = arrayList3.size();
        int i12 = 0;
        while (true) {
            SparseBooleanArray sparseBooleanArray = c0337g.f1124c;
            if (i12 >= size) {
                sparseBooleanArray.clear();
                return c0337g;
            }
            C0338h c0338h = (C0338h) arrayList3.get(i12);
            float[] fArr = c0338h.f1134c;
            float f8 = 0.0f;
            for (float f9 : fArr) {
                if (f9 > 0.0f) {
                    f8 += f9;
                }
            }
            if (f8 != 0.0f) {
                int length = fArr.length;
                for (int i13 = 0; i13 < length; i13++) {
                    float f10 = fArr[i13];
                    if (f10 > 0.0f) {
                        fArr[i13] = f10 / f8;
                    }
                }
            }
            ArrayList arrayList4 = c0337g.f1122a;
            int size2 = arrayList4.size();
            int i14 = 0;
            C0336f c0336f = null;
            float f11 = 0.0f;
            while (i14 < size2) {
                C0336f c0336f2 = (C0336f) arrayList4.get(i14);
                float[] m850b = c0336f2.m850b();
                float f12 = m850b[1];
                float[] fArr2 = c0338h.f1132a;
                if (f12 < fArr2[0] || f12 > fArr2[2]) {
                    i8 = size;
                } else {
                    float f13 = m850b[2];
                    float[] fArr3 = c0338h.f1133b;
                    if (f13 < fArr3[0] || f13 > fArr3[2] || sparseBooleanArray.get(c0336f2.f1115d)) {
                        i8 = size;
                    } else {
                        float[] m850b2 = c0336f2.m850b();
                        C0336f c0336f3 = c0337g.f1125d;
                        int i15 = c0336f3 != null ? c0336f3.f1116e : 1;
                        i8 = size;
                        float[] fArr4 = c0338h.f1134c;
                        float f14 = fArr4[0];
                        float abs = f14 > 0.0f ? (1.0f - Math.abs(m850b2[1] - fArr2[1])) * f14 : 0.0f;
                        float f15 = fArr4[1];
                        float abs2 = f15 > 0.0f ? (1.0f - Math.abs(m850b2[2] - fArr3[1])) * f15 : 0.0f;
                        float f16 = fArr4[2];
                        float f17 = abs + abs2 + (f16 > 0.0f ? (c0336f2.f1116e / i15) * f16 : 0.0f);
                        if (c0336f == null || f17 > f11) {
                            c0336f = c0336f2;
                            f11 = f17;
                        }
                    }
                }
                i14++;
                size = i8;
            }
            int i16 = size;
            if (c0336f != null) {
                sparseBooleanArray.append(c0336f.f1115d, true);
            }
            c0337g.f1123b.put(c0338h, c0336f);
            i12++;
            size = i16;
        }
    }

    /* renamed from: b */
    public VolumeProvider m848b() {
        C0335e c0335e;
        if (((VolumeProvider) this.f1110e) != null) {
            c0335e = this;
        } else if (Build.VERSION.SDK_INT >= 30) {
            c0335e = this;
            c0335e.f1110e = new C3649d(c0335e, this.f1106a, this.f1107b, this.f1108c, (String) this.f1109d, 0);
        } else {
            c0335e = this;
            c0335e.f1110e = new C3650e(c0335e, c0335e.f1106a, c0335e.f1107b, c0335e.f1108c, 0);
        }
        return (VolumeProvider) c0335e.f1110e;
    }

    public C0335e(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.f1110e = arrayList;
        this.f1106a = 16;
        this.f1107b = 12544;
        this.f1108c = -1;
        ArrayList arrayList2 = new ArrayList();
        this.f1111f = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(C0337g.f1121e);
            this.f1109d = bitmap;
            arrayList.add(C0338h.f1126d);
            arrayList.add(C0338h.f1127e);
            arrayList.add(C0338h.f1128f);
            arrayList.add(C0338h.f1129g);
            arrayList.add(C0338h.f1130h);
            arrayList.add(C0338h.f1131i);
            return;
        }
        throw new IllegalArgumentException("Bitmap is not valid");
    }
}
