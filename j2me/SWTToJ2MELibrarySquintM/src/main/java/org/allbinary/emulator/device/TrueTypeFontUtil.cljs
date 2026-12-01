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
  (JR/fdefault this :preResourceImageUtil nil)
  (JR/fdefault this :widthFloatArray nil)
  (JR/fdefault this :fontImage nil)
  (JR/fdefault this :widthScale 0.0)
    (JR/fset this :preResourceImageUtil (JR/scall 'PreResourceImageUtil :jm_getInstance_0))
    (JR/fset this :fontImage (JR/sget 'OpenGLESImage "NULL_OPENGL_IMAGE"))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TrueTypeFontUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
        (TrueTypeFontUtilBase/jinit_1 this 2) (jinitfields this)
        (if (JR/scall 'AvianUtil :jm_isAvian_0)
            (do
            (JR/fset this :widthFloatArray (JR/afrom "FLOAT" 1 [1504.0 967.0 527.0 961.0 957.0 1087.0 920.0 954.0 973.0 961.0 955.0 1296.0 1013.0 1106.0 1167.0 815.0 815.0 1216.0 1110.0 170.0 520.0 1056.0 815.0 1448.0 1142.0 1345.0 927.0 1345.0 1030.0 920.0 1096.0 1119.0 1219.0 1841.0 1166.0 1147.0 1005.0 879.0 965.0 792.0 964.0 927.0 753.0 1034.0 916.0 196.0 469.0 877.0 166.0 1563.0 916.0 1007.0 965.0 964.0 631.0 777.0 649.0 917.0 1026.0 1548.0 993.0 1028.0 795.0 241.0 798.0 241.0 905.0 1477.0 393.0 961.0 961.0 961.0 961.0 555.0 1029.0 1010.0 1378.0 952.0 952.0 952.0 952.0 463.0 463.0 926.0 961.0 491.0 930.0 457.0 457.0 644.0 643.0 326.0 186.0 1219.0 241.0 1599.0 961.0 302.0 711.0 961.0 961.0 710.0 141.0 1504.0 1504.0 1504.0 1504.0 1504.0 1504.0 1504.0 1504.0])))
            (do
            (JR/fset this :widthFloatArray (JR/afrom "FLOAT" 1 [1504.0 967.0 527.0 961.0 957.0 1087.0 920.0 954.0 973.0 961.0 955.0 1296.0 1013.0 1106.0 1167.0 815.0 815.0 1216.0 1110.0 170.0 520.0 1056.0 815.0 1448.0 1142.0 1345.0 927.0 1345.0 1030.0 920.0 1096.0 1119.0 1219.0 1841.0 1166.0 1147.0 1005.0 879.0 965.0 792.0 964.0 927.0 753.0 1034.0 916.0 196.0 469.0 877.0 166.0 1563.0 916.0 1007.0 965.0 964.0 631.0 777.0 649.0 917.0 1026.0 1548.0 993.0 1028.0 795.0 241.0 798.0 241.0 905.0 1477.0 393.0 961.0 555.0 1029.0 1010.0 1378.0 952.0 463.0 463.0 926.0 961.0 491.0 930.0 457.0 457.0 644.0 643.0 326.0 186.0 1219.0 241.0 1599.0 961.0 302.0 711.0 961.0 961.0 710.0 141.0 1504.0 1504.0]))))
        (JR/fset this :widthScale (if (JR/eq (JR/fget this :scale) 2) 1.2 1.0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TrueTypeFontUtil)] (jinit_0 o) o))

    
(defn jm_getFontBitmapGL_4 [this p_gl p_filename p_cellSize p_basicColor]
  (let [ l_gl (volatile! p_gl) l_filename (volatile! p_filename) l_cellSize (volatile! p_cellSize) l_basicColor (volatile! p_basicColor) l_canvasStrings (volatile! nil) l_openGLCapabilities (volatile! nil) l_FONT_ATLAS_512 (volatile! nil) l_image (volatile! nil) l_FONT_ATLAS_1024 (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/eq (JR/fget this :fontImage) (JR/sget 'OpenGLESImage "NULL_OPENGL_IMAGE"))
                (do
                (vreset! l_canvasStrings (JR/scall 'CanvasStrings :jm_getInstance_0))
                (vreset! l_openGLCapabilities (JR/scall 'OpenGLCapabilities :jm_getInstance_0))
                (if (and (JR/invoke @l_openGLCapabilities :jm_isTextureSizeValid_1 1024) (JR/eq (JR/fget this :scale) 2))
                    (do
                    (vreset! l_FONT_ATLAS_1024 "/font_1024.png")
                    (vreset! l_image (JR/scall 'Image :jm_createImageFromInputStream_1 (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getResourceAsStream_1 @l_FONT_ATLAS_1024)))
                    (JR/invoke @l_image :jm_setName_1 (JR/fget @l_canvasStrings :FONT_ATLAS))
                    (JR/fset this :fontImage (JR/invoke (JR/fget this :preResourceImageUtil) :jm_encapsulate_1 @l_image)))
                    (if (JR/invoke @l_openGLCapabilities :jm_isTextureSizeValid_1 512)
                    (do
                    (vreset! l_FONT_ATLAS_512 "/font_512.png")
                    (vreset! l_image (JR/scall 'Image :jm_createImageFromInputStream_1 (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getResourceAsStream_1 @l_FONT_ATLAS_512)))
                    (JR/invoke @l_image :jm_setName_1 (JR/fget @l_canvasStrings :FONT_ATLAS))
                    (JR/fset this :fontImage (JR/invoke (JR/fget this :preResourceImageUtil) :jm_encapsulate_1 @l_image)))
                    (do
                    (vreset! l_FONT_ATLAS_512 "/font_512.png")
                    (vreset! l_image (JR/scall 'Image :jm_createImageFromInputStream_1 (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getResourceAsStream_1 @l_FONT_ATLAS_512)))
                    (JR/invoke @l_image :jm_setName_1 (JR/fget @l_canvasStrings :FONT_ATLAS))
                    (JR/fset this :fontImage (JR/invoke (JR/fget this :preResourceImageUtil) :jm_encapsulate_1 @l_image)))))
                (JR/jreturn (JR/fget this :fontImage)))
                (do
                (JR/jreturn (JR/fget this :fontImage)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :EXCEPTION) @l_e)
            (JR/jthrow (JR/jvm-new java.lang.RuntimeException))) :else (throw jt))))))))
(JR/signature 'TrueTypeFontUtil :jm_getFontBitmapGL_4 "Ljavax/microedition/khronos/opengles/GL10;Ljava/lang/String;ILorg/allbinary/graphics/color/BasicColor;" 'jm_getFontBitmapGL_4)

    
(defn jm_saveFontAtlasAsFile_0 [this]
  (let [ l_image (volatile! nil) l_imageLoader (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_pixels (volatile! nil) l_imageData (volatile! nil) l_index (volatile! nil) l_row (volatile! nil)]
        (vreset! l_image (JR/invoke this :jm_getFontBitmap_3 nil (JR/fget this :cellSize) (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :WHITE)))
        (vreset! l_imageLoader (ImageLoader/jnew_0))
        (vreset! l_width (JR/invoke @l_image :jm_getWidth_0))
        (vreset! l_height (JR/invoke @l_image :jm_getHeight_0))
        (vreset! l_pixels (JR/anew "INT" 1 (JR/imul @l_width @l_height)))
        (JR/invoke @l_image :jm_getRGB_7 @l_pixels 0 @l_width 0 0 @l_width @l_height)
        (vreset! l_imageData (ImageData/jnew_4 @l_width @l_height 32 (PaletteData/jnew_3 (int 0xFF0000) (int 0xFF00) (int 0xFF))))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_pixels)) (do (JR/vinc l_index 1 :int false))
            (JR/aset* @l_pixels @l_index (bit-and (JR/aget* @l_pixels @l_index) (int 0xFFFFFF)))))
        (do (vreset! l_row 0)
            (JR/jfor false false (< @l_row @l_height) (do (JR/vinc l_row 1 :int false))
            (JR/invoke @l_imageData :jm_setPixels_5 0 @l_row @l_width @l_pixels (JR/imul @l_row @l_width))))
        (JR/fset @l_imageData :transparentPixel (JR/invoke @l_imageData :jm_getPixel_2 0 0))
        (JR/fset @l_imageLoader :data (JR/afrom "Object" 1 [@l_imageData]))
        (JR/invoke @l_imageLoader :jm_save_2 (str (JR/s (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :PERIOD)) (JR/s (JR/fget (JR/scall 'CanvasStrings :jm_getInstance_0) :FONT_ATLAS))) (JR/sget 'SWT "IMAGE_PNG"))))

    
(defn jm_getFontBitmap_3 [this p_filename p_cellSize p_basicColor]
  (let [ l_filename (volatile! p_filename) l_cellSize (volatile! p_cellSize) l_basicColor (volatile! p_basicColor) l_cellsPerRow2 (volatile! nil) l_cellsPerRow3 (volatile! nil) l_cellsPerRow4 (volatile! nil) l_cellsPerRow5 (volatile! nil) l_cellsPerRow6 (volatile! nil) l_cellsPerRow7 (volatile! nil) l_image (volatile! nil) l_graphics (volatile! nil) l_biggestHeight (volatile! nil) l_bounds (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_index (volatile! nil)]
        (vreset! l_cellsPerRow2 (* (JR/fget this :CELLS_PER_ROW) 2))
        (vreset! l_cellsPerRow3 (* (JR/fget this :CELLS_PER_ROW) 3))
        (vreset! l_cellsPerRow4 (* (JR/fget this :CELLS_PER_ROW) 4))
        (vreset! l_cellsPerRow5 (* (JR/fget this :CELLS_PER_ROW) 5))
        (vreset! l_cellsPerRow6 (* (JR/fget this :CELLS_PER_ROW) 6))
        (vreset! l_cellsPerRow7 (* (JR/fget this :CELLS_PER_ROW) 7))
        (vreset! l_image (JR/scall 'Image :jm_createImage_2 (JR/fget this :textureSize) (JR/fget this :textureSize)))
        (vreset! l_graphics (JR/invoke @l_image :jm_getGraphics_0))
        (JR/invoke @l_graphics :jm_setColor_1 (JR/invoke @l_basicColor :jm_intValue_0))
        (vreset! l_biggestHeight 0)
        (vreset! l_bounds (Rectangle/jnew_3 (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 0 0) @l_cellSize @l_cellSize))
        (vreset! l_x 0)
        (vreset! l_y 0)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/fget this :size)) (do (JR/vinc l_index 1 :int false))
            (JR/aset* (JR/fget this :characterArray) 0 (JR/invoke (JR/fget this :pattern) :jm_charAt_1 @l_index))
            (JR/aset* (JR/fget this :_characterWidth) @l_index (JR/invoke @l_bounds :jm_getMaxX_0))
            (if (> (int (JR/unchecked-subtract (JR/invoke @l_bounds :jm_getMaxY_0) (JR/invoke (JR/invoke @l_bounds :jm_getPoint_0) :jm_getX_0))) @l_biggestHeight)
                (do
                (vreset! l_biggestHeight (int (JR/unchecked-subtract (JR/invoke @l_bounds :jm_getMaxY_0) (JR/invoke (JR/invoke @l_bounds :jm_getPoint_0) :jm_getX_0))))))
            (vreset! l_x (* (rem @l_index (JR/fget this :CELLS_PER_ROW)) @l_cellSize))
            (vreset! l_x (int (JR/unchecked-add @l_x (JR/ishr @l_cellSize 1))))
            (vreset! l_x (int (JR/unchecked-subtract @l_x (JR/ishr (JR/aget* (JR/fget this :_characterWidth) @l_index) 1))))
            (vreset! l_y (int (JR/unchecked-negate (JR/c2i (JR/ishr @l_cellSize 1)))))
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
            (JR/invoke @l_graphics :jm_drawChar_4 (JR/aget* (JR/fget this :characterArray) 0) @l_x @l_y 0)))
        @l_image))
(JR/signature 'TrueTypeFontUtil :jm_getFontBitmap_3 "Ljava/lang/String;ILorg/allbinary/graphics/color/BasicColor;" 'jm_getFontBitmap_3)

    
(defn jm_getFontWidths_2 [this p_filename p_fontSize]
  (let [ l_filename (volatile! p_filename) l_fontSize (volatile! p_fontSize) l_commonStrings (volatile! nil) l_shortPatternIndex (volatile! nil) l_w (volatile! nil) l_index (volatile! nil)]
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/fget this :size)) (do (JR/vinc l_index 1 :int false))
            (JR/aset* (JR/fget this :characterArray) 0 (JR/invoke (JR/fget this :pattern) :jm_charAt_1 @l_index))
            (if (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \space))
                (do
                (JR/aset* (JR/fget this :_characterWidth) @l_index (JR/idiv @l_fontSize 4)))
                (do
                (vreset! l_shortPatternIndex (JR/invoke (JR/fget this :shortPattern) :jm_indexOf_1 (JR/aget* (JR/fget this :characterArray) 0)))
                (vreset! l_w (int (JR/unchecked-add (JR/d2i (/ (double (JR/aget* (JR/fget this :widthFloatArray) @l_shortPatternIndex)) 75.0)) 19)))
                (JR/aset* (JR/fget this :_characterWidth) @l_index @l_w)
                (if (or (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \.)) (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \1)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (JR/add (JR/aget* (JR/fget this :_characterWidth) @l_index) 4))))
                (if (and (>= (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \a)) (< (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \k)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (- (JR/aget* (JR/fget this :_characterWidth) @l_index) 2))))
                (if (and (>= (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \k)) (< (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \v)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (- (JR/aget* (JR/fget this :_characterWidth) @l_index) 4))))
                (if (and (>= (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \v)) (< (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \z)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (- (JR/aget* (JR/fget this :_characterWidth) @l_index) 8))))
                (if (== (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \D))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (- (JR/aget* (JR/fget this :_characterWidth) @l_index) 4))))
                (if (and (>= (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \A)) (<= (JR/aget* (JR/fget this :characterArray) 0) (JR/c2i \Z)))
                    (do
                    (JR/aset* (JR/fget this :_characterWidth) @l_index (- (JR/aget* (JR/fget this :_characterWidth) @l_index) 2))))))
            (JR/aset* (JR/fget this :_characterWidth) @l_index (JR/i32 (* (JR/aget* (JR/fget this :_characterWidth) @l_index) (JR/fget this :widthScale))))))
        (JR/fget this :_characterWidth)))
(JR/signature 'TrueTypeFontUtil :jm_getFontWidths_2 "Ljava/lang/String;I" 'jm_getFontWidths_2)



