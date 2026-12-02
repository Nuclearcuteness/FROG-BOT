package p132P3;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import android.view.animation.AnimationUtils;
import java.util.ArrayList;
import p188W.AbstractC5147m;
import p248c5.AbstractC6537b;
import p325l1.AbstractC9554b;
import p334m1.C10112d;

/* renamed from: P3.a */
/* loaded from: classes3.dex */
public abstract class AbstractC3493a {

    /* renamed from: a */
    public static final int[] f12677a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};

    /* renamed from: b */
    public static final int[] f12678b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};

    /* renamed from: c */
    public static final int[] f12679c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};

    /* renamed from: d */
    public static final int[] f12680d = {R.attr.name, R.attr.pathData, R.attr.fillType};

    /* renamed from: e */
    public static final int[] f12681e = {R.attr.drawable};

    /* renamed from: f */
    public static final int[] f12682f = {R.attr.name, R.attr.animation};

    /* renamed from: g */
    public static final int[] f12683g = {R.attr.interpolator, R.attr.duration, R.attr.startOffset, R.attr.repeatCount, R.attr.repeatMode, R.attr.valueFrom, R.attr.valueTo, R.attr.valueType};

    /* renamed from: h */
    public static final int[] f12684h = {R.attr.ordering};

    /* renamed from: i */
    public static final int[] f12685i = {R.attr.valueFrom, R.attr.valueTo, R.attr.valueType, R.attr.propertyName};

    /* renamed from: j */
    public static final int[] f12686j = {R.attr.value, R.attr.interpolator, R.attr.valueType, R.attr.fraction};

    /* renamed from: k */
    public static final int[] f12687k = {R.attr.propertyName, R.attr.pathData, R.attr.propertyXName, R.attr.propertyYName};

    /* JADX WARN: Code restructure failed: missing block: B:10:0x03a1, code lost:
    
        r2 = new android.animation.Animator[r10.size()];
        r3 = r10.size();
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x03ac, code lost:
    
        if (r1 >= r3) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x03ae, code lost:
    
        r4 = r10.get(r1);
        r1 = r1 + 1;
        r2[r11] = (android.animation.Animator) r4;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x03bc, code lost:
    
        if (r32 != 0) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x03be, code lost:
    
        r31.playTogether(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x03c1, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x03c2, code lost:
    
        r31.playSequentially(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x03c5, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x039d, code lost:
    
        if (r31 == null) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x039f, code lost:
    
        if (r10 == null) goto L217;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0375 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0379  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Animator m6492a(Context context, Resources resources, Resources.Theme theme, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i8) {
        int i9;
        PropertyValuesHolder[] propertyValuesHolderArr;
        AttributeSet attributeSet2;
        int i10;
        String str;
        PropertyValuesHolder propertyValuesHolder;
        int size;
        float fraction;
        int i11;
        int i12;
        int i13;
        String str2;
        Keyframe ofFloat;
        Resources.Theme theme2;
        int i14;
        AttributeSet attributeSet3;
        Resources resources2;
        XmlResourceParser xmlResourceParser2;
        ValueAnimator valueAnimator;
        int depth = xmlResourceParser.getDepth();
        ValueAnimator valueAnimator2 = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlResourceParser.next();
            boolean z8 = false;
            int i15 = 3;
            if (next == 3 && xmlResourceParser.getDepth() <= depth) {
                break;
            }
            int i16 = 1;
            if (next == 1) {
                break;
            }
            int i17 = 2;
            if (next == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("objectAnimator")) {
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    m6495d(context, resources, theme, attributeSet, objectAnimator, xmlResourceParser);
                    valueAnimator = objectAnimator;
                } else if (name.equals("animator")) {
                    valueAnimator = m6495d(context, resources, theme, attributeSet, null, xmlResourceParser);
                } else {
                    Resources resources3 = resources;
                    Resources.Theme theme3 = theme;
                    XmlResourceParser xmlResourceParser3 = xmlResourceParser;
                    if (name.equals("set")) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        TypedArray m15841g = AbstractC9554b.m15841g(resources3, theme3, attributeSet, f12684h);
                        if (xmlResourceParser3.getAttributeValue("http://schemas.android.com/apk/res/android", "ordering") != null) {
                            theme2 = theme3;
                            i14 = m15841g.getInt(0, 0);
                            attributeSet3 = attributeSet;
                            xmlResourceParser2 = xmlResourceParser3;
                            resources2 = resources3;
                        } else {
                            theme2 = theme3;
                            i14 = 0;
                            attributeSet3 = attributeSet;
                            resources2 = resources3;
                            xmlResourceParser2 = xmlResourceParser3;
                        }
                        m6492a(context, resources2, theme2, xmlResourceParser2, attributeSet3, animatorSet2, i14);
                        valueAnimator2 = animatorSet2;
                        m15841g.recycle();
                        i9 = depth;
                        if (animatorSet != null && !z8) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(valueAnimator2);
                        }
                        depth = i9;
                    } else {
                        String str3 = "propertyValuesHolder";
                        if (!name.equals("propertyValuesHolder")) {
                            throw new RuntimeException("Unknown animator name: " + xmlResourceParser.getName());
                        }
                        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser3);
                        ArrayList arrayList2 = null;
                        while (true) {
                            int eventType = xmlResourceParser3.getEventType();
                            if (eventType == i15 || eventType == i16) {
                                break;
                            }
                            if (eventType != i17) {
                                xmlResourceParser3.next();
                            } else {
                                if (xmlResourceParser3.getName().equals(str3)) {
                                    TypedArray m15841g2 = AbstractC9554b.m15841g(resources3, theme3, asAttributeSet, f12685i);
                                    String m15837c = AbstractC9554b.m15837c(m15841g2, xmlResourceParser3, "propertyName", i15);
                                    int i18 = !(xmlResourceParser3.getAttributeValue("http://schemas.android.com/apk/res/android", "valueType") != null) ? 4 : m15841g2.getInt(i17, 4);
                                    attributeSet2 = asAttributeSet;
                                    int i19 = i18;
                                    ArrayList arrayList3 = null;
                                    while (true) {
                                        int next2 = xmlResourceParser3.next();
                                        i10 = depth;
                                        if (next2 == 3 || next2 == 1) {
                                            break;
                                        }
                                        if (xmlResourceParser3.getName().equals("keyframe")) {
                                            int[] iArr = f12686j;
                                            str2 = str3;
                                            if (i19 == 4) {
                                                TypedArray m15841g3 = AbstractC9554b.m15841g(resources3, theme3, Xml.asAttributeSet(xmlResourceParser3), iArr);
                                                TypedValue peekValue = !AbstractC9554b.m15838d(xmlResourceParser3, "value") ? null : m15841g3.peekValue(0);
                                                int i20 = (peekValue == null || !m6494c(peekValue.type)) ? 0 : 3;
                                                m15841g3.recycle();
                                                i19 = i20;
                                            }
                                            TypedArray m15841g4 = AbstractC9554b.m15841g(resources3, theme3, Xml.asAttributeSet(xmlResourceParser3), iArr);
                                            float f8 = AbstractC9554b.m15838d(xmlResourceParser3, "fraction") ? m15841g4.getFloat(3, -1.0f) : -1.0f;
                                            TypedValue peekValue2 = !AbstractC9554b.m15838d(xmlResourceParser3, "value") ? null : m15841g4.peekValue(0);
                                            boolean z9 = peekValue2 != null;
                                            int i21 = i19 == 4 ? (z9 && m6494c(peekValue2.type)) ? 3 : 0 : i19;
                                            if (!z9) {
                                                ofFloat = i21 == 0 ? Keyframe.ofFloat(f8) : Keyframe.ofInt(f8);
                                            } else if (i21 == 0) {
                                                ofFloat = Keyframe.ofFloat(f8, xmlResourceParser3.getAttributeValue("http://schemas.android.com/apk/res/android", "value") != null ? m15841g4.getFloat(0, 0.0f) : 0.0f);
                                            } else if (i21 == 1 || i21 == 3) {
                                                ofFloat = Keyframe.ofInt(f8, xmlResourceParser3.getAttributeValue("http://schemas.android.com/apk/res/android", "value") != null ? m15841g4.getInt(0, 0) : 0);
                                            } else {
                                                ofFloat = null;
                                            }
                                            int resourceId = xmlResourceParser3.getAttributeValue("http://schemas.android.com/apk/res/android", "interpolator") != null ? m15841g4.getResourceId(1, 0) : 0;
                                            if (resourceId > 0) {
                                                ofFloat.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
                                            }
                                            m15841g4.recycle();
                                            if (ofFloat != null) {
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                }
                                                arrayList3.add(ofFloat);
                                            }
                                            xmlResourceParser3.next();
                                        } else {
                                            str2 = str3;
                                        }
                                        resources3 = resources;
                                        theme3 = theme;
                                        depth = i10;
                                        str3 = str2;
                                    }
                                    str = str3;
                                    if (arrayList3 == null || (size = arrayList3.size()) <= 0) {
                                        propertyValuesHolder = null;
                                    } else {
                                        Keyframe keyframe = (Keyframe) arrayList3.get(0);
                                        Keyframe keyframe2 = (Keyframe) arrayList3.get(size - 1);
                                        float fraction2 = keyframe2.getFraction();
                                        int i22 = size;
                                        Class cls = Integer.TYPE;
                                        Class cls2 = Float.TYPE;
                                        if (fraction2 < 1.0f) {
                                            if (fraction2 < 0.0f) {
                                                keyframe2.setFraction(1.0f);
                                            } else {
                                                arrayList3.add(arrayList3.size(), keyframe2.getType() == cls2 ? Keyframe.ofFloat(1.0f) : keyframe2.getType() == cls ? Keyframe.ofInt(1.0f) : Keyframe.ofObject(1.0f));
                                                i22++;
                                                fraction = keyframe.getFraction();
                                                if (fraction != 0.0f) {
                                                    if (fraction < 0.0f) {
                                                        keyframe.setFraction(0.0f);
                                                    } else {
                                                        arrayList3.add(0, keyframe.getType() == cls2 ? Keyframe.ofFloat(0.0f) : keyframe.getType() == cls ? Keyframe.ofInt(0.0f) : Keyframe.ofObject(0.0f));
                                                        i22++;
                                                    }
                                                }
                                                i11 = i22;
                                                Keyframe[] keyframeArr = new Keyframe[i11];
                                                arrayList3.toArray(keyframeArr);
                                                i12 = 0;
                                                while (i12 < i11) {
                                                    Keyframe keyframe3 = keyframeArr[i12];
                                                    if (keyframe3.getFraction() < 0.0f) {
                                                        if (i12 == 0) {
                                                            keyframe3.setFraction(0.0f);
                                                        } else {
                                                            int i23 = i11 - 1;
                                                            if (i12 == i23) {
                                                                keyframe3.setFraction(1.0f);
                                                            } else {
                                                                int i24 = i12;
                                                                for (int i25 = i12 + 1; i25 < i23 && keyframeArr[i25].getFraction() < 0.0f; i25++) {
                                                                    i24 = i25;
                                                                }
                                                                float fraction3 = (keyframeArr[i24 + 1].getFraction() - keyframeArr[i12 - 1].getFraction()) / ((i24 - i12) + 2);
                                                                int i26 = i12;
                                                                while (i26 <= i24) {
                                                                    keyframeArr[i26].setFraction(keyframeArr[i26 - 1].getFraction() + fraction3);
                                                                    i26++;
                                                                    i11 = i11;
                                                                }
                                                                i13 = i11;
                                                                i12++;
                                                                i11 = i13;
                                                            }
                                                        }
                                                    }
                                                    i13 = i11;
                                                    i12++;
                                                    i11 = i13;
                                                }
                                                propertyValuesHolder = PropertyValuesHolder.ofKeyframe(m15837c, keyframeArr);
                                                if (i19 == 3) {
                                                    propertyValuesHolder.setEvaluator(C3499g.f12699a);
                                                }
                                            }
                                        }
                                        fraction = keyframe.getFraction();
                                        if (fraction != 0.0f) {
                                        }
                                        i11 = i22;
                                        Keyframe[] keyframeArr2 = new Keyframe[i11];
                                        arrayList3.toArray(keyframeArr2);
                                        i12 = 0;
                                        while (i12 < i11) {
                                        }
                                        propertyValuesHolder = PropertyValuesHolder.ofKeyframe(m15837c, keyframeArr2);
                                        if (i19 == 3) {
                                        }
                                    }
                                    if (propertyValuesHolder == null) {
                                        propertyValuesHolder = m6493b(m15841g2, i18, 0, 1, m15837c);
                                    }
                                    if (propertyValuesHolder != null) {
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        arrayList2.add(propertyValuesHolder);
                                    }
                                    m15841g2.recycle();
                                } else {
                                    attributeSet2 = asAttributeSet;
                                    i10 = depth;
                                    str = str3;
                                }
                                xmlResourceParser.next();
                                resources3 = resources;
                                theme3 = theme;
                                xmlResourceParser3 = xmlResourceParser;
                                asAttributeSet = attributeSet2;
                                depth = i10;
                                str3 = str;
                                i15 = 3;
                                i16 = 1;
                                i17 = 2;
                            }
                        }
                        i9 = depth;
                        if (arrayList2 != null) {
                            int size2 = arrayList2.size();
                            propertyValuesHolderArr = new PropertyValuesHolder[size2];
                            for (int i27 = 0; i27 < size2; i27++) {
                                propertyValuesHolderArr[i27] = (PropertyValuesHolder) arrayList2.get(i27);
                            }
                        } else {
                            propertyValuesHolderArr = null;
                        }
                        if (propertyValuesHolderArr != null && (valueAnimator2 instanceof ValueAnimator)) {
                            valueAnimator2.setValues(propertyValuesHolderArr);
                        }
                        z8 = true;
                        if (animatorSet != null) {
                            if (arrayList == null) {
                            }
                            arrayList.add(valueAnimator2);
                        }
                        depth = i9;
                    }
                }
                valueAnimator2 = valueAnimator;
                i9 = depth;
                if (animatorSet != null) {
                }
                depth = i9;
            }
        }
    }

    /* renamed from: b */
    public static PropertyValuesHolder m6493b(TypedArray typedArray, int i8, int i9, int i10, String str) {
        PropertyValuesHolder ofFloat;
        TypedValue peekValue = typedArray.peekValue(i9);
        boolean z8 = peekValue != null;
        int i11 = z8 ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i10);
        boolean z9 = peekValue2 != null;
        int i12 = z9 ? peekValue2.type : 0;
        if (i8 == 4) {
            i8 = ((z8 && m6494c(i11)) || (z9 && m6494c(i12))) ? 3 : 0;
        }
        boolean z10 = i8 == 0;
        PropertyValuesHolder propertyValuesHolder = null;
        if (i8 == 2) {
            String string = typedArray.getString(i9);
            String string2 = typedArray.getString(i10);
            C10112d[] m11519x = AbstractC6537b.m11519x(string);
            C10112d[] m11519x2 = AbstractC6537b.m11519x(string2);
            if (m11519x != null || m11519x2 != null) {
                if (m11519x != null) {
                    C3498f c3498f = new C3498f();
                    if (m11519x2 == null) {
                        return PropertyValuesHolder.ofObject(str, c3498f, m11519x);
                    }
                    if (AbstractC6537b.m11514s(m11519x, m11519x2)) {
                        return PropertyValuesHolder.ofObject(str, c3498f, m11519x, m11519x2);
                    }
                    throw new InflateException(AbstractC5147m.m8444o(" Can't morph from ", string, " to ", string2));
                }
                if (m11519x2 != null) {
                    return PropertyValuesHolder.ofObject(str, new C3498f(), m11519x2);
                }
            }
            return null;
        }
        C3499g c3499g = i8 == 3 ? C3499g.f12699a : null;
        if (z10) {
            if (z8) {
                float dimension = i11 == 5 ? typedArray.getDimension(i9, 0.0f) : typedArray.getFloat(i9, 0.0f);
                if (z9) {
                    ofFloat = PropertyValuesHolder.ofFloat(str, dimension, i12 == 5 ? typedArray.getDimension(i10, 0.0f) : typedArray.getFloat(i10, 0.0f));
                } else {
                    ofFloat = PropertyValuesHolder.ofFloat(str, dimension);
                }
            } else {
                ofFloat = PropertyValuesHolder.ofFloat(str, i12 == 5 ? typedArray.getDimension(i10, 0.0f) : typedArray.getFloat(i10, 0.0f));
            }
            propertyValuesHolder = ofFloat;
        } else if (z8) {
            int dimension2 = i11 == 5 ? (int) typedArray.getDimension(i9, 0.0f) : m6494c(i11) ? typedArray.getColor(i9, 0) : typedArray.getInt(i9, 0);
            if (z9) {
                propertyValuesHolder = PropertyValuesHolder.ofInt(str, dimension2, i12 == 5 ? (int) typedArray.getDimension(i10, 0.0f) : m6494c(i12) ? typedArray.getColor(i10, 0) : typedArray.getInt(i10, 0));
            } else {
                propertyValuesHolder = PropertyValuesHolder.ofInt(str, dimension2);
            }
        } else if (z9) {
            propertyValuesHolder = PropertyValuesHolder.ofInt(str, i12 == 5 ? (int) typedArray.getDimension(i10, 0.0f) : m6494c(i12) ? typedArray.getColor(i10, 0) : typedArray.getInt(i10, 0));
        }
        if (propertyValuesHolder != null && c3499g != null) {
            propertyValuesHolder.setEvaluator(c3499g);
        }
        return propertyValuesHolder;
    }

    /* renamed from: c */
    public static boolean m6494c(int i8) {
        return i8 >= 28 && i8 <= 31;
    }

    /* renamed from: d */
    public static ValueAnimator m6495d(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ObjectAnimator objectAnimator, XmlResourceParser xmlResourceParser) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        int i8 = 0;
        TypedArray m15841g = AbstractC9554b.m15841g(resources, theme, attributeSet, f12683g);
        TypedArray m15841g2 = AbstractC9554b.m15841g(resources, theme, attributeSet, f12687k);
        ValueAnimator valueAnimator3 = objectAnimator == null ? new ValueAnimator() : objectAnimator;
        long j8 = AbstractC9554b.m15838d(xmlResourceParser, "duration") ? m15841g.getInt(1, 300) : 300;
        long j9 = !(xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startOffset") != null) ? 0 : m15841g.getInt(2, 0);
        int i9 = !(xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "valueType") != null) ? 4 : m15841g.getInt(7, 4);
        if (xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "valueFrom") != null && xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "valueTo") != null) {
            if (i9 == 4) {
                TypedValue peekValue = m15841g.peekValue(5);
                boolean z8 = peekValue != null;
                int i10 = z8 ? peekValue.type : 0;
                TypedValue peekValue2 = m15841g.peekValue(6);
                boolean z9 = peekValue2 != null;
                i9 = ((z8 && m6494c(i10)) || (z9 && m6494c(z9 ? peekValue2.type : 0))) ? 3 : 0;
            }
            PropertyValuesHolder m6493b = m6493b(m15841g, i9, 5, 6, "");
            if (m6493b != null) {
                valueAnimator3.setValues(m6493b);
            }
        }
        valueAnimator3.setDuration(j8);
        valueAnimator3.setStartDelay(j9);
        valueAnimator3.setRepeatCount(xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "repeatCount") != null ? m15841g.getInt(3, 0) : 0);
        valueAnimator3.setRepeatMode(xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "repeatMode") != null ? m15841g.getInt(4, 1) : 1);
        if (m15841g2 != null) {
            ObjectAnimator objectAnimator2 = (ObjectAnimator) valueAnimator3;
            String m15837c = AbstractC9554b.m15837c(m15841g2, xmlResourceParser, "pathData", 1);
            if (m15837c != null) {
                String m15837c2 = AbstractC9554b.m15837c(m15841g2, xmlResourceParser, "propertyXName", 2);
                String m15837c3 = AbstractC9554b.m15837c(m15841g2, xmlResourceParser, "propertyYName", 3);
                if (i9 != 2) {
                }
                if (m15837c2 == null && m15837c3 == null) {
                    throw new InflateException(m15841g2.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path path = new Path();
                try {
                    C10112d.m16176b(AbstractC6537b.m11519x(m15837c), path);
                    PathMeasure pathMeasure = new PathMeasure(path, false);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Float.valueOf(0.0f));
                    float f8 = 0.0f;
                    do {
                        f8 += pathMeasure.getLength();
                        arrayList.add(Float.valueOf(f8));
                    } while (pathMeasure.nextContour());
                    PathMeasure pathMeasure2 = new PathMeasure(path, false);
                    int min = Math.min(100, ((int) (f8 / 0.5f)) + 1);
                    float[] fArr = new float[min];
                    float[] fArr2 = new float[min];
                    float[] fArr3 = new float[2];
                    float f9 = f8 / (min - 1);
                    valueAnimator = valueAnimator3;
                    float f10 = 0.0f;
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        if (i11 >= min) {
                            break;
                        }
                        int i13 = i11;
                        pathMeasure2.getPosTan(f10 - ((Float) arrayList.get(i12)).floatValue(), fArr3, null);
                        fArr[i13] = fArr3[0];
                        fArr2[i13] = fArr3[1];
                        int i14 = i12 + 1;
                        f10 += f9;
                        if (i14 < arrayList.size() && f10 > ((Float) arrayList.get(i14)).floatValue()) {
                            pathMeasure2.nextContour();
                            i12 = i14;
                        }
                        i11 = i13 + 1;
                    }
                    PropertyValuesHolder ofFloat = m15837c2 != null ? PropertyValuesHolder.ofFloat(m15837c2, fArr) : null;
                    PropertyValuesHolder ofFloat2 = m15837c3 != null ? PropertyValuesHolder.ofFloat(m15837c3, fArr2) : null;
                    if (ofFloat == null) {
                        objectAnimator2.setValues(ofFloat2);
                    } else if (ofFloat2 == null) {
                        objectAnimator2.setValues(ofFloat);
                    } else {
                        objectAnimator2.setValues(ofFloat, ofFloat2);
                    }
                    i8 = 0;
                } catch (RuntimeException e3) {
                    throw new RuntimeException("Error in parsing ".concat(m15837c), e3);
                }
            } else {
                valueAnimator = valueAnimator3;
                i8 = 0;
                objectAnimator2.setPropertyName(AbstractC9554b.m15837c(m15841g2, xmlResourceParser, "propertyName", 0));
            }
        } else {
            valueAnimator = valueAnimator3;
        }
        if (xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "interpolator") != null) {
            i8 = m15841g.getResourceId(i8, i8);
        }
        if (i8 > 0) {
            valueAnimator2 = valueAnimator;
            valueAnimator2.setInterpolator(AnimationUtils.loadInterpolator(context, i8));
        } else {
            valueAnimator2 = valueAnimator;
        }
        m15841g.recycle();
        if (m15841g2 != null) {
            m15841g2.recycle();
        }
        return valueAnimator2;
    }
}
