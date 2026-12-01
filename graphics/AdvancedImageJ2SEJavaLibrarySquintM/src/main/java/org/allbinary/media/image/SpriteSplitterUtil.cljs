;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.media.image

(ns SpriteSplitterUtil (:require-macros [JR]))

(JR/register 'SpriteSplitterUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (SpriteSplitterUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :ANIMATIONS_LABELS nil)
  (JR/fdefault this :DIRECTIONAL_ANIMATIONS nil)
  (JR/fdefault this :HORIZONTAL_ANIMATIONS nil)
  (JR/fdefault this :HORIZONTAL_SPRITE nil)
  (JR/fdefault this :ROW_NAME nil)
  (JR/fdefault this :_ROW nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :ANIMATIONS_LABELS (JR/afrom "String" 1 ["Row Total:" "Column Total:" "Column Total:" "Row Total:" "Column Total:" "Row Total:"]))
    (JR/fset this :DIRECTIONAL_ANIMATIONS "Directional DLRU")
    (JR/fset this :HORIZONTAL_ANIMATIONS "Horizontal Animations")
    (JR/fset this :HORIZONTAL_SPRITE "Horizontal A=R=Y F=C=X")
    (JR/fset this :ROW_NAME (JR/afrom "String" 1 ["idle" "walk" "attack" "defeat"]))
    (JR/fset this :_ROW "_row")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'SpriteSplitterUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (SpriteSplitterUtil/jstatic_instance)))

    
(defn jm_process_9 [this p_imageProcessorInput p_totalFrames p_totalAnimations p_widthReduction p_heightReduction p_increaseWidth p_increaseHeight p_spriteType p_visitor]
  (let [ l_imageProcessorInput (volatile! p_imageProcessorInput) l_totalFrames (volatile! p_totalFrames) l_totalAnimations (volatile! p_totalAnimations) l_widthReduction (volatile! p_widthReduction) l_heightReduction (volatile! p_heightReduction) l_increaseWidth (volatile! p_increaseWidth) l_increaseHeight (volatile! p_increaseHeight) l_spriteType (volatile! p_spriteType) l_visitor (volatile! p_visitor) l_bufferedImage (volatile! nil) l_generatedBufferedImageArray (volatile! nil) l_bufferedImageArray (volatile! nil) l_totalFrames2 (volatile! nil) l_cellHeight (volatile! nil) l_cellWidth (volatile! nil) l_columns (volatile! nil) l_rows (volatile! nil) l_nameEnding (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_index3 (volatile! nil) l_index2 (volatile! nil) l_imageUnifierProperties (volatile! nil) l_imageUnifierCell (volatile! nil) l_tempBufferedImageArray (volatile! nil) l_generatedBufferedImage (volatile! nil) l_imageUtil (volatile! nil) l_index (volatile! nil)]
        (vreset! l_bufferedImage nil)
        (vreset! l_generatedBufferedImageArray nil)
        (vreset! l_bufferedImageArray (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_bufferedImageArray)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_bufferedImage (JR/aget* @l_bufferedImageArray @l_index))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_spriteType this (JR/fget (JR/fget this :commonStrings) :RUN))
            (if (JR/eq @l_spriteType (JR/fget this :HORIZONTAL_SPRITE))
                (do
                (vreset! l_cellHeight (JR/div (JR/invoke @l_bufferedImage :jm_getHeight_0) @l_totalAnimations))
                (vreset! l_cellWidth (JR/div (JR/invoke @l_bufferedImage :jm_getWidth_0) @l_totalFrames))
                (vreset! l_columns @l_totalFrames)
                (vreset! l_rows @l_totalAnimations)
                (vreset! l_generatedBufferedImageArray (JR/anew "Object" 2 @l_rows @l_columns))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Processing Individual Cells columns: ") (JR/s @l_columns))) (JR/s " rows: "))) (JR/s @l_rows)) this (JR/fget (JR/fget this :commonStrings) :RUN))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Processing Individual Cells cellHeight: ") (JR/s @l_cellHeight))) (JR/s " cellWidth: "))) (JR/s @l_cellWidth)) this (JR/fget (JR/fget this :commonStrings) :RUN))
                (vreset! l_imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
                (vreset! l_nameEnding nil)
                (vreset! l_x 0)
                (vreset! l_y 0)
                (do (vreset! l_index2 0)
                    (JR/jfor false false (< @l_index2 @l_rows) (do (JR/vinc l_index2 1 :int false))
                    (vreset! l_y (JR/imul @l_cellHeight @l_index2))
                    (do (vreset! l_index3 0)
                        (JR/jfor false false (< @l_index3 @l_columns) (do (JR/vinc l_index3 1 :int false))
                        (vreset! l_x (JR/imul @l_cellWidth @l_index3))
                        (JR/aset* (JR/aget* @l_generatedBufferedImageArray @l_index2) @l_index3 (JR/invoke @l_bufferedImage :jm_getSubimage_4 (int (JR/unchecked-add @l_x @l_widthReduction)) (int (JR/unchecked-add @l_y @l_heightReduction)) (int (JR/unchecked-subtract @l_cellWidth (JR/imul @l_widthReduction 2))) (int (JR/unchecked-subtract @l_cellHeight (JR/imul @l_heightReduction 2)))))
                        (if (or (not (== @l_increaseWidth 0)) (not (== @l_increaseHeight 0)))
                            (do
                            (JR/aset* (JR/aget* @l_generatedBufferedImageArray @l_index2) @l_index3 (JR/invoke @l_imageUtil :jm_createBufferedImageAllowTranslate_5 (JR/aget* (JR/aget* @l_generatedBufferedImageArray @l_index2) @l_index3) (int (JR/unchecked-add @l_cellWidth @l_increaseWidth)) (int (JR/unchecked-add @l_cellHeight @l_increaseHeight)) false true))))
                        (vreset! l_nameEnding (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_appendint_1 @l_index2) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :UNDERSCORE)) :jm_appendint_1 @l_index3)))
                        (JR/invoke @l_visitor :jm_visit_3 (JR/aget* (JR/aget* @l_generatedBufferedImageArray @l_index2) @l_index3) @l_nameEnding @l_index)))))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Processing Rows from Cells" this (JR/fget (JR/fget this :commonStrings) :RUN))
                (vreset! l_imageUnifierProperties (ImageUnifierProperties/jnew_0))
                (JR/invoke @l_imageUnifierProperties :jm_setRows_1 (JR/s 1))
                (JR/invoke @l_imageUnifierProperties :jm_setColumns_1 (JR/s @l_columns))
                (vreset! l_imageUnifierCell (ImageUnifierCell/jnew_2 (JR/s (int (JR/unchecked-subtract @l_cellWidth (JR/imul 2 @l_widthReduction)))) (JR/s (int (JR/unchecked-subtract @l_cellHeight (JR/imul 2 @l_heightReduction))))))
                (JR/invoke @l_imageUnifierProperties :jm_setImageUnifierCell_1 @l_imageUnifierCell)
                (do (vreset! l_index2 0)
                    (JR/jfor false false (< @l_index2 @l_rows) (do (JR/vinc l_index2 1 :int false))
                    (vreset! l_y (JR/imul @l_cellHeight @l_index2))
                    (vreset! l_tempBufferedImageArray (JR/anew "Object" 1 @l_columns))
                    (do (vreset! l_index3 0)
                        (JR/jfor false false (< @l_index3 @l_columns) (do (JR/vinc l_index3 1 :int false))
                        (JR/aset* @l_tempBufferedImageArray @l_index3 (JR/aget* (JR/aget* @l_generatedBufferedImageArray @l_index2) @l_index3))
                        (vreset! l_nameEnding (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_appendint_1 @l_index2) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :UNDERSCORE)) :jm_appendint_1 1) :jm_append_1 (JR/fget this :_ROW))))))
                    (vreset! l_generatedBufferedImage (JR/invoke (JR/scall 'ImageUnifierUtil :jm_getInstance_0) :jm_getImage_2 @l_tempBufferedImageArray @l_imageUnifierProperties))
                    (JR/invoke @l_visitor :jm_visit_3 @l_generatedBufferedImage @l_nameEnding @l_index))))
                (if (JR/eq @l_spriteType (JR/fget this :HORIZONTAL_ANIMATIONS))
                (do
                nil)
                (if (JR/eq @l_spriteType (JR/fget this :DIRECTIONAL_ANIMATIONS))
                (do
                (vreset! l_totalFrames2 4)
                (vreset! l_cellHeight (JR/div (JR/invoke @l_bufferedImage :jm_getHeight_0) @l_totalFrames2))
                (vreset! l_cellWidth (JR/div (JR/invoke @l_bufferedImage :jm_getWidth_0) @l_totalAnimations))
                (vreset! l_columns @l_totalAnimations)
                (vreset! l_rows @l_totalFrames2)
                (vreset! l_generatedBufferedImageArray (JR/anew "Object" 2 @l_rows @l_columns))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Processing Individual Cells for each Direction" this (JR/fget (JR/fget this :commonStrings) :RUN))
                (vreset! l_nameEnding nil)
                (vreset! l_x 0)
                (vreset! l_y 0)
                (do (vreset! l_index2 0)
                    (JR/jfor false false (< @l_index2 @l_rows) (do (JR/vinc l_index2 1 :int false))
                    (vreset! l_y (JR/imul @l_cellHeight @l_index2))
                    (do (vreset! l_index3 0)
                        (JR/jfor false false (< @l_index3 @l_columns) (do (JR/vinc l_index3 1 :int false))
                        (vreset! l_x (JR/imul @l_cellWidth @l_index3))
                        (JR/aset* (JR/aget* @l_generatedBufferedImageArray @l_index2) @l_index3 (JR/invoke @l_bufferedImage :jm_getSubimage_4 (int (JR/unchecked-add @l_x @l_widthReduction)) (int (JR/unchecked-add @l_y @l_heightReduction)) (int (JR/unchecked-subtract @l_cellWidth (JR/imul @l_widthReduction 2))) (int (JR/unchecked-subtract @l_cellHeight (JR/imul @l_heightReduction 2)))))
                        (if (or (not (== @l_increaseWidth 0)) (not (== @l_increaseHeight 0)))
                            (do
                            (JR/aset* (JR/aget* @l_generatedBufferedImageArray @l_index2) @l_index3 (JR/invoke (JR/scall 'ImageUtil :jm_getInstance_0) :jm_createBufferedImageAllowTranslate_5 (JR/aget* (JR/aget* @l_generatedBufferedImageArray @l_index2) @l_index3) (int (JR/unchecked-add @l_cellWidth @l_increaseWidth)) (int (JR/unchecked-add @l_cellHeight @l_increaseHeight)) false true))))
                        (vreset! l_nameEnding (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/aget* (JR/fget (JR/fget this :commonStrings) :DIRECTION_NAME) @l_index2)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :UNDERSCORE)) :jm_appendint_1 @l_index3)))
                        (JR/invoke @l_visitor :jm_visit_3 (JR/aget* (JR/aget* @l_generatedBufferedImageArray @l_index2) @l_index3) @l_nameEnding @l_index)))))
                (vreset! l_imageUnifierProperties (ImageUnifierProperties/jnew_0))
                (JR/invoke @l_imageUnifierProperties :jm_setRows_1 (JR/s 1))
                (JR/invoke @l_imageUnifierProperties :jm_setColumns_1 (JR/s @l_columns))
                (vreset! l_imageUnifierCell (ImageUnifierCell/jnew_2 (JR/add (JR/s (int (JR/unchecked-subtract @l_cellWidth (JR/imul 2 @l_widthReduction)))) @l_increaseWidth) (JR/s (int (JR/unchecked-add (int (JR/unchecked-subtract @l_cellHeight (JR/imul 2 @l_heightReduction))) @l_increaseHeight)))))
                (JR/invoke @l_imageUnifierProperties :jm_setImageUnifierCell_1 @l_imageUnifierCell)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Processing Rows from Cells for each Direction" this (JR/fget (JR/fget this :commonStrings) :RUN))
                (do (vreset! l_index2 0)
                    (JR/jfor false false (< @l_index2 @l_rows) (do (JR/vinc l_index2 1 :int false))
                    (vreset! l_y (JR/imul @l_cellHeight @l_index2))
                    (vreset! l_tempBufferedImageArray (JR/anew "Object" 1 @l_columns))
                    (do (vreset! l_index3 0)
                        (JR/jfor false false (< @l_index3 @l_columns) (do (JR/vinc l_index3 1 :int false))
                        (JR/aset* @l_tempBufferedImageArray @l_index3 (JR/aget* (JR/aget* @l_generatedBufferedImageArray @l_index2) @l_index3))
                        (vreset! l_nameEnding (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/aget* (JR/fget (JR/fget this :commonStrings) :DIRECTION_NAME) @l_index2)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :UNDERSCORE)) :jm_appendint_1 1) :jm_append_1 (JR/fget this :_ROW))))))
                    (vreset! l_generatedBufferedImage (JR/invoke (JR/scall 'ImageUnifierUtil :jm_getInstance_0) :jm_getImage_2 @l_tempBufferedImageArray @l_imageUnifierProperties))
                    (JR/invoke @l_visitor :jm_visit_3 @l_generatedBufferedImage @l_nameEnding @l_index)))))))))))
(JR/signature 'SpriteSplitterUtil :jm_process_9 "Lorg/allbinary/media/image/ImageProcessorInput;IIIIIILjava/lang/String;Lorg/allbinary/media/image/ImageProcessedVisitor;" 'jm_process_9)



