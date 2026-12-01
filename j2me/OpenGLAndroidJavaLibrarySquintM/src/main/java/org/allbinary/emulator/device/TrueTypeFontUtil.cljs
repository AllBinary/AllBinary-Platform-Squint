;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2011 AllBinary 
;; 
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;; 
;; Created By: Travis Berthelot 
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.emulator.device

;;TTF
(ns TrueTypeFontUtil (:require-macros [JR]))

(JR/register 'TrueTypeFontUtil 'TrueTypeFontUtilBase '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TrueTypeFontUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :preResourceImageUtil nil)
  (JR/fdefault this :realFontSize 0)
  (JR/fdefault this :fontImage nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :preResourceImageUtil (JR/scall 'PreResourceImageUtil :jm_getInstance_0))
    (JR/fset this :realFontSize 18)
    (JR/fset this :fontImage (JR/sget 'OpenGLESImage "NULL_OPENGL_IMAGE"))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TrueTypeFontUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
        (TrueTypeFontUtilBase/jinit_1 this 1) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TrueTypeFontUtil)] (jinit_0 o) o))

    
(defn jm_saveFontAtlasAsFile_0 [this]
  (let [ l_commonStrings (volatile! nil) l_file (volatile! nil) l_path (volatile! nil) l_fos (volatile! nil) l_bitmap (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (vreset! l_file (JR/invoke (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getContext_0) :jm_getFilesDir_0))
            (vreset! l_path (str (JR/s (JR/invoke @l_file :jm_getAbsolutePath_0)) (JR/s (JR/fget (JR/scall 'CanvasStrings :jm_getInstance_0) :FONT_ATLAS))))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_path this (JR/fget @l_commonStrings :CONSTRUCTOR))
            (vreset! l_fos (JR/jvm-new java.io.FileOutputStream @l_path))
            (vreset! l_bitmap (JR/invoke (JR/invoke (JR/fget (JR/fget this :fontImage) :openGLBitmap) :jm_getImage_0) :jm_getBitmap_0))
            (JR/invoke @l_bitmap :jm_compress_3 (JR/fget (JR/sget 'Bitmap "CompressFormat") :PNG) 100 @l_fos))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :EXCEPTION) @l_e)) :else (throw jt)))))))

    
(defn jm_getFontBitmapGL_4 [this p_gl p_filename p_cellSize p_basicColor]
  (let [ l_gl (volatile! p_gl) l_filename (volatile! p_filename) l_cellSize (volatile! p_cellSize) l_basicColor (volatile! p_basicColor) l_cellsPerRow2 (volatile! nil) l_cellsPerRow3 (volatile! nil) l_cellsPerRow4 (volatile! nil) l_cellsPerRow5 (volatile! nil) l_cellsPerRow6 (volatile! nil) l_cellsPerRow7 (volatile! nil) l_typeface (volatile! nil) l_textureSize (volatile! nil) l_bitmap (volatile! nil) l_canvas (volatile! nil) l_paint (volatile! nil) l_biggestHeight (volatile! nil) l_bounds (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_index (volatile! nil) l_image (volatile! nil)]
        (if (JR/eq (JR/fget this :fontImage) (JR/sget 'OpenGLESImage "NULL_OPENGL_IMAGE"))
            (do
            (vreset! l_cellsPerRow2 (* (JR/fget this :CELLS_PER_ROW) 2))
            (vreset! l_cellsPerRow3 (* (JR/fget this :CELLS_PER_ROW) 3))
            (vreset! l_cellsPerRow4 (* (JR/fget this :CELLS_PER_ROW) 4))
            (vreset! l_cellsPerRow5 (* (JR/fget this :CELLS_PER_ROW) 5))
            (vreset! l_cellsPerRow6 (* (JR/fget this :CELLS_PER_ROW) 6))
            (vreset! l_cellsPerRow7 (* (JR/fget this :CELLS_PER_ROW) 7))
            (vreset! l_typeface (JR/sget 'Typeface "DEFAULT"))
            (vreset! l_textureSize (JR/invoke this :jm_getAsTextureSize_1 (* (JR/fget this :CELLS_PER_ROW) @l_cellSize)))
            (vreset! l_bitmap (JR/scall 'Bitmap :jm_createBitmap_3 @l_textureSize @l_textureSize (JR/fget (JR/sget 'Bitmap "Config") :ARGB_8888)))
            (vreset! l_canvas (Canvas/jnew_1 @l_bitmap))
            (vreset! l_paint (Paint/jnew_0))
            (JR/invoke @l_paint :jm_setTypeface_1 @l_typeface)
            (JR/invoke @l_paint :jm_setTextSize_1 (JR/f32 (JR/fget this :realFontSize)))
            (JR/invoke @l_paint :jm_setAlpha_1 (JR/fget @l_basicColor :alpha))
            (JR/invoke @l_paint :jm_setColor_1 (JR/invoke @l_basicColor :jm_intValue_0))
            (vreset! l_biggestHeight 0)
            (vreset! l_bounds (Rect/jnew_0))
            (vreset! l_x 0)
            (vreset! l_y 0)
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/fget this :size)) (do (JR/vinc l_index 1 :int false))
                (JR/aset* (JR/fget this :characterArray) 0 (JR/invoke (JR/fget this :pattern) :jm_charAt_1 @l_index))
                (JR/invoke @l_paint :jm_getTextBounds_4 (JR/fget this :characterArray) 0 1 @l_bounds)
                (JR/aset* (JR/fget this :_characterWidth) @l_index (JR/fget @l_bounds :right))
                (if (> (- (JR/fget @l_bounds :bottom) (JR/fget @l_bounds :top)) @l_biggestHeight)
                    (do
                    (vreset! l_biggestHeight (- (JR/fget @l_bounds :bottom) (JR/fget @l_bounds :top)))))
                (vreset! l_x (* (rem @l_index (JR/fget this :CELLS_PER_ROW)) @l_cellSize))
                (vreset! l_x (int (JR/unchecked-add @l_x (JR/ishr @l_cellSize 1))))
                (vreset! l_x (int (JR/unchecked-subtract @l_x (JR/ishr (JR/aget* (JR/fget this :_characterWidth) @l_index) 1))))
                (vreset! l_y 0)
                (if (>= @l_index (JR/fget this :CELLS_PER_ROW))
                    (do
                    (vreset! l_y (int (JR/unchecked-add @l_y @l_cellSize)))))
                (if (>= @l_index @l_cellsPerRow2)
                    (do
                    (vreset! l_y (int (JR/unchecked-add @l_y @l_cellSize)))))
                (if (>= @l_index @l_cellsPerRow3)
                    (do
                    (vreset! l_y (int (JR/unchecked-add @l_y @l_cellSize)))))
                (if (>= @l_index @l_cellsPerRow4)
                    (do
                    (vreset! l_y (int (JR/unchecked-add @l_y @l_cellSize)))))
                (if (>= @l_index @l_cellsPerRow5)
                    (do
                    (vreset! l_y (int (JR/unchecked-add @l_y @l_cellSize)))))
                (if (>= @l_index @l_cellsPerRow6)
                    (do
                    (vreset! l_y (int (JR/unchecked-add @l_y @l_cellSize)))))
                (if (>= @l_index @l_cellsPerRow7)
                    (do
                    (vreset! l_y (int (JR/unchecked-add @l_y @l_cellSize)))))
                (vreset! l_y (int (JR/unchecked-add @l_y @l_cellSize)))
                (vreset! l_y (int (JR/unchecked-subtract @l_y (JR/ishr @l_cellSize 2))))
                (JR/invoke @l_canvas :jm_drawText_6 (JR/fget this :characterArray) 0 1 (- (JR/f32 @l_x) 3.0) (- (JR/f32 @l_y) 6.0) @l_paint)))
            (JR/invoke @l_canvas :jm_save_0)
            (vreset! l_image (JR/scall 'AndroidImmutableImage :jm_create_1 @l_bitmap))
            (JR/fset this :fontImage (JR/invoke (JR/fget this :preResourceImageUtil) :jm_encapsulate_1 @l_image))
            (JR/fget this :fontImage))
            (do
            (JR/fget this :fontImage)))))
(JR/signature 'TrueTypeFontUtil :jm_getFontBitmapGL_4 "Ljavax/microedition/khronos/opengles/GL10;Ljava/lang/String;ILorg/allbinary/graphics/color/BasicColor;" 'jm_getFontBitmapGL_4)

    
(defn jm_getFontWidths_2 [this p_filename p_fontSize]
  (let [ l_filename (volatile! p_filename) l_fontSize (volatile! p_fontSize) l_typeface (volatile! nil) l_paint (volatile! nil) l_bounds (volatile! nil) l_index (volatile! nil)]
        (vreset! l_typeface (JR/sget 'Typeface "DEFAULT"))
        (vreset! l_paint (Paint/jnew_0))
        (JR/invoke @l_paint :jm_setTypeface_1 @l_typeface)
        (JR/invoke @l_paint :jm_setTextSize_1 (JR/f32 @l_fontSize))
        (JR/invoke @l_paint :jm_setARGB_4 255 255 255 255)
        (vreset! l_bounds (Rect/jnew_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/fget this :size)) (do (JR/vinc l_index 1 :int false))
            (JR/aset* (JR/fget this :characterArray) 0 (JR/invoke (JR/fget this :pattern) :jm_charAt_1 @l_index))
            (JR/invoke @l_paint :jm_getTextBounds_4 (JR/fget this :characterArray) 0 1 @l_bounds)
            (if (< @l_index (JR/fget this :lastCapIndex))
                (do
                (if (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \1))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (JR/add (JR/fget @l_bounds :right) 3)))
                    (if (or (or (or (or (or (or (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \J)) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \V))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \2))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \9))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \I))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \N))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \U)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (JR/add (JR/fget @l_bounds :right) 1)))
                    (if (or (or (or (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \4)) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \C))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \E))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \O)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (- (JR/fget @l_bounds :right) 2)))
                    (if (or (or (or (or (or (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \B)) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \D))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \G))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \H))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \T))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \W)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (- (JR/fget @l_bounds :right) 3)))
                    (if (or (or (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \A)) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \Q))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \R)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (- (JR/fget @l_bounds :right) 5)))
                    (if (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \M))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (- (JR/fget @l_bounds :right) 6)))
                    (if (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \m))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (- (JR/fget @l_bounds :right) 8)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (JR/fget @l_bounds :right)))))))))))
                (do
                (if (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \space))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (JR/add (JR/fget @l_bounds :right) 10)))
                    (if (or (or (or (or (or (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \l)) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \i))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \j))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \.))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \!))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \|)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (JR/add (JR/fget @l_bounds :right) 6)))
                    (if (or (or (or (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \f)) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \t))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \u))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \v)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (JR/add (JR/fget @l_bounds :right) 1)))
                    (if (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \r))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (JR/add (JR/fget @l_bounds :right) 2)))
                    (if (or (or (or (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \a)) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \b))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \g))) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \u)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (- (JR/fget @l_bounds :right) 1)))
                    (if (or (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \o)) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \e)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (- (JR/fget @l_bounds :right) 2)))
                    (if (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \m))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (- (JR/fget @l_bounds :right) 7)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (JR/fget @l_bounds :right))))))))))))))
        (JR/aset* (JR/fget this :_characterWidth) 0 (int (JR/unchecked-subtract (JR/ishr @l_fontSize 1) 2)))
        (JR/fget this :_characterWidth)))
(JR/signature 'TrueTypeFontUtil :jm_getFontWidths_2 "Ljava/lang/String;I" 'jm_getFontWidths_2)



