package p146R0;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;
import p195W6.AbstractC5444k;

/* renamed from: R0.z */
/* loaded from: classes.dex */
public final class C3748z extends Canvas {

    /* renamed from: a */
    public Canvas f13561a;

    @Override // android.graphics.Canvas
    public final boolean clipOutPath(Path path) {
        C3729g c3729g = C3729g.f13523a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return c3729g.m6908a(canvas, path);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(RectF rectF) {
        C3729g c3729g = C3729g.f13523a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return c3729g.m6912e(canvas, rectF);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path, Region.Op op) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.clipPath(path, op);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF, Region.Op op) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.clipRect(rectF, op);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void concat(Matrix matrix) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.concat(matrix);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void disableZ() {
        C3730h c3730h = C3730h.f13524a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            c3730h.m6913a(canvas);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawARGB(int i8, int i9, int i10, int i11) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawARGB(i8, i9, i10, i11);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawArc(RectF rectF, float f8, float f9, boolean z8, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawArc(rectF, f8, f9, z8, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, float f8, float f9, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, f8, f9, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmapMesh(Bitmap bitmap, int i8, int i9, float[] fArr, int i10, int[] iArr, int i11, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawBitmapMesh(bitmap, i8, i9, fArr, i10, iArr, i11, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawCircle(float f8, float f9, float f10, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawCircle(f8, f9, f10, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i8) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawColor(i8);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float f8, float f9, RectF rectF2, float f10, float f11, Paint paint) {
        C3730h c3730h = C3730h.f13524a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            c3730h.m6917e(canvas, rectF, f8, f9, rectF2, f10, f11, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawGlyphs(int[] iArr, int i8, float[] fArr, int i9, int i10, Font font, Paint paint) {
        C3732j c3732j = C3732j.f13526a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            c3732j.m6925a(canvas, iArr, i8, fArr, i9, i10, font, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLine(float f8, float f9, float f10, float f11, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawLine(f8, f9, f10, f11, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, int i8, int i9, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawLines(fArr, i8, i9, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawOval(RectF rectF, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawOval(rectF, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPaint(Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawPaint(paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, Rect rect, Paint paint) {
        C3732j c3732j = C3732j.f13526a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            c3732j.m6926b(canvas, ninePatch, rect, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPath(Path path, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawPath(path, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawPicture(picture);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoint(float f8, float f9, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawPoint(f8, f9, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, int i8, int i9, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawPoints(fArr, i8, i9, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(char[] cArr, int i8, int i9, float[] fArr, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawPosText(cArr, i8, i9, fArr, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRGB(int i8, int i9, int i10) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawRGB(i8, i9, i10);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(RectF rectF, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawRect(rectF, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRenderNode(RenderNode renderNode) {
        C3730h c3730h = C3730h.f13524a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            c3730h.m6919g(canvas, renderNode);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(RectF rectF, float f8, float f9, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawRoundRect(rectF, f8, f9, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(char[] cArr, int i8, int i9, float f8, float f9, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawText(cArr, i8, i9, f8, f9, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(char[] cArr, int i8, int i9, Path path, float f8, float f9, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawTextOnPath(cArr, i8, i9, path, f8, f9, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(char[] cArr, int i8, int i9, int i10, int i11, float f8, float f9, boolean z8, Paint paint) {
        C3728f c3728f = C3728f.f13522a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            c3728f.m6907b(canvas, cArr, i8, i9, i10, i11, f8, f9, z8, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawVertices(Canvas.VertexMode vertexMode, int i8, float[] fArr, int i9, float[] fArr2, int i10, int[] iArr, int i11, short[] sArr, int i12, int i13, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawVertices(vertexMode, i8, fArr, i9, fArr2, i10, iArr, i11, sArr, i12, i13, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void enableZ() {
        C3730h c3730h = C3730h.f13524a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            c3730h.m6921i(canvas);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean getClipBounds(Rect rect) {
        Canvas canvas = this.f13561a;
        if (canvas == null) {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
        boolean clipBounds = canvas.getClipBounds(rect);
        if (clipBounds) {
            rect.set(0, 0, rect.width(), Integer.MAX_VALUE);
        }
        return clipBounds;
    }

    @Override // android.graphics.Canvas
    public final int getDensity() {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.getDensity();
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final DrawFilter getDrawFilter() {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.getDrawFilter();
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getHeight() {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.getHeight();
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void getMatrix(Matrix matrix) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.getMatrix(matrix);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapHeight() {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.getMaximumBitmapHeight();
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapWidth() {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.getMaximumBitmapWidth();
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getSaveCount() {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.getSaveCount();
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getWidth() {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.getWidth();
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean isOpaque() {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.isOpaque();
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.quickReject(rectF, edgeType);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void restore() {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.restore();
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void restoreToCount(int i8) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.restoreToCount(i8);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void rotate(float f8) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.rotate(f8);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final int save() {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.save();
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint, int i8) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.saveLayer(rectF, paint, i8);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i8, int i9) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(rectF, i8, i9);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void scale(float f8, float f9) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.scale(f8, f9);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setBitmap(Bitmap bitmap) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.setBitmap(bitmap);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setDensity(int i8) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.setDensity(i8);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setDrawFilter(DrawFilter drawFilter) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.setDrawFilter(drawFilter);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setMatrix(Matrix matrix) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.setMatrix(matrix);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void skew(float f8, float f9) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.skew(f8, f9);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void translate(float f8, float f9) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.translate(f8, f9);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(Rect rect) {
        C3729g c3729g = C3729g.f13523a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return c3729g.m6911d(canvas, rect);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.clipPath(path);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect, Region.Op op) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.clipRect(rect, op);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawArc(float f8, float f9, float f10, float f11, float f12, float f13, boolean z8, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawArc(f8, f9, f10, f11, f12, f13, z8, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, RectF rectF, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, rect, rectF, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j8) {
        C3730h c3730h = C3730h.f13524a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            c3730h.m6915c(canvas, j8);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawLines(fArr, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawOval(float f8, float f9, float f10, float f11, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawOval(f8, f9, f10, f11, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, RectF rectF, Paint paint) {
        C3732j c3732j = C3732j.f13526a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            c3732j.m6927c(canvas, ninePatch, rectF, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, RectF rectF) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawPicture(picture, rectF);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawPoints(fArr, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(String str, float[] fArr, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawPosText(str, fArr, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(Rect rect, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawRect(rect, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(float f8, float f9, float f10, float f11, float f12, float f13, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawRoundRect(f8, f9, f10, f11, f12, f13, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, float f8, float f9, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawText(str, f8, f9, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(String str, Path path, float f8, float f9, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawTextOnPath(str, path, f8, f9, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF) {
        C3731i c3731i = C3731i.f13525a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return c3731i.m6924c(canvas, rectF);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.saveLayer(rectF, paint);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i8) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(rectF, i8);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(float f8, float f9, float f10, float f11) {
        C3729g c3729g = C3729g.f13523a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return c3729g.m6909b(canvas, f8, f9, f10, f11);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.clipRect(rectF);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, Rect rect2, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, rect, rect2, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i8, PorterDuff.Mode mode) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawColor(i8, mode);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, Rect rect) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawPicture(picture, rect);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(float f8, float f9, float f10, float f11, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawRect(f8, f9, f10, f11, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, int i8, int i9, float f8, float f9, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawText(str, i8, i9, f8, f9, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.quickReject(path, edgeType);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f8, float f9, float f10, float f11, Paint paint, int i8) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.saveLayer(f8, f9, f10, f11, paint, i8);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f8, float f9, float f10, float f11, int i8, int i9) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(f8, f9, f10, f11, i8, i9);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(int i8, int i9, int i10, int i11) {
        C3729g c3729g = C3729g.f13523a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return c3729g.m6910c(canvas, i8, i9, i10, i11);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.clipRect(rect);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i8, int i9, float f8, float f9, int i10, int i11, boolean z8, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawBitmap(iArr, i8, i9, f8, f9, i10, i11, z8, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i8, BlendMode blendMode) {
        C3730h c3730h = C3730h.f13524a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            c3730h.m6914b(canvas, i8, blendMode);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(CharSequence charSequence, int i8, int i9, float f8, float f9, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawText(charSequence, i8, i9, f8, f9, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path) {
        C3731i c3731i = C3731i.f13525a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return c3731i.m6923b(canvas, path);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f8, float f9, float f10, float f11, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.saveLayer(f8, f9, f10, f11, paint);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f8, float f9, float f10, float f11, int i8) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(f8, f9, f10, f11, i8);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f8, float f9, float f10, float f11, Region.Op op) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.clipRect(f8, f9, f10, f11, op);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i8, int i9, int i10, int i11, int i12, int i13, boolean z8, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawBitmap(iArr, i8, i9, i10, i11, i12, i13, z8, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j8, BlendMode blendMode) {
        C3730h c3730h = C3730h.f13524a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            c3730h.m6916d(canvas, j8, blendMode);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        C3730h c3730h = C3730h.f13524a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            c3730h.m6918f(canvas, rectF, fArr, rectF2, fArr2, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(CharSequence charSequence, int i8, int i9, int i10, int i11, float f8, float f9, boolean z8, Paint paint) {
        C3728f c3728f = C3728f.f13522a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            c3728f.m6906a(canvas, charSequence, i8, i9, i10, i11, f8, f9, z8, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f8, float f9, float f10, float f11, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.quickReject(f8, f9, f10, f11, edgeType);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f8, float f9, float f10, float f11) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.clipRect(f8, f9, f10, f11);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, matrix, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f8, float f9, float f10, float f11) {
        C3731i c3731i = C3731i.f13525a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return c3731i.m6922a(canvas, f8, f9, f10, f11);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(int i8, int i9, int i10, int i11) {
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            return canvas.clipRect(i8, i9, i10, i11);
        }
        AbstractC5444k.m9032l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(MeasuredText measuredText, int i8, int i9, int i10, int i11, float f8, float f9, boolean z8, Paint paint) {
        C3730h c3730h = C3730h.f13524a;
        Canvas canvas = this.f13561a;
        if (canvas != null) {
            c3730h.m6920h(canvas, measuredText, i8, i9, i10, i11, f8, f9, z8, paint);
        } else {
            AbstractC5444k.m9032l("nativeCanvas");
            throw null;
        }
    }
}
