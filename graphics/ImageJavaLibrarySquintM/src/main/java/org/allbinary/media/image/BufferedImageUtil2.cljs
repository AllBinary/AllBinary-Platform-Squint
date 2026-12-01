;; Generated Code Do Not Modify
;; package org.allbinary.media.image

(ns BufferedImageUtil2 (:require-macros [JR]))

(JR/register 'BufferedImageUtil2 nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (BufferedImageUtil2/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageUtil nil)
    (JR/fset this :imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BufferedImageUtil2)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (BufferedImageUtil2/jstatic_instance)))

    
(defn jm_createSpriteImage_1 [this p_bufferedImageArray]
  (let [ l_bufferedImageArray (volatile! p_bufferedImageArray) l_columns (volatile! nil) l_max (volatile! nil) l_rows (volatile! nil) l_bufferedImage (volatile! nil) l_g (volatile! nil) l_columnIndex (volatile! nil) l_rowIndex (volatile! nil) l_index (volatile! nil)]
        (vreset! l_columns (JR/alen @l_bufferedImageArray))
        (vreset! l_max @l_columns)
        (vreset! l_rows 0)
        (if (< (JR/alen @l_bufferedImageArray) @l_columns)
            (do
            (vreset! l_columns (JR/alen @l_bufferedImageArray))))
        (vreset! l_rows (JR/idiv (JR/alen @l_bufferedImageArray) @l_columns))
        (if (not (== (rem (JR/alen @l_bufferedImageArray) @l_columns) 0))
            (do
            (JR/vinc l_rows 1 :int false)))
        (vreset! l_bufferedImage (JR/invoke (JR/fget this :imageUtil) :jm_create_2 (* (JR/invoke (JR/aget* @l_bufferedImageArray 0) :jm_getWidth_1 nil) @l_columns) (* (JR/invoke (JR/aget* @l_bufferedImageArray 0) :jm_getHeight_1 nil) @l_rows)))
        (vreset! l_g (JR/invoke @l_bufferedImage :jm_createGraphics_0))
        (vreset! l_columnIndex 0)
        (vreset! l_rowIndex 0)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_bufferedImageArray)) (do (JR/vinc l_index 1 :int false))
            (if (and (not (== (JR/idiv @l_index @l_max) 0)) (== (rem @l_index @l_max) 0))
                (do
                (JR/vinc l_rowIndex 1 :int false)
                (vreset! l_columnIndex 0)))
            (JR/invoke @l_g :jm_drawImage_6 (JR/aget* @l_bufferedImageArray @l_index) (* (JR/invoke (JR/aget* @l_bufferedImageArray @l_index) :jm_getWidth_1 nil) @l_columnIndex) (* (JR/invoke (JR/aget* @l_bufferedImageArray @l_index) :jm_getHeight_1 nil) @l_rowIndex) (JR/invoke (JR/aget* @l_bufferedImageArray @l_index) :jm_getWidth_1 nil) (JR/invoke (JR/aget* @l_bufferedImageArray @l_index) :jm_getHeight_1 nil) nil)
            (JR/vinc l_columnIndex 1 :int false)))
        (JR/invoke @l_g :jm_dispose_0)
        @l_bufferedImage))
(JR/signature 'BufferedImageUtil2 :jm_createSpriteImage_1 "[Ljava/awt/image/BufferedImage;" 'jm_createSpriteImage_1)



