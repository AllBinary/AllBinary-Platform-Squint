;; Generated Code Do Not Modify
;; package org.allbinary.logic.visual.media

(ns ImageIOUtil (:require-macros [JR]))

(JR/register 'ImageIOUtil nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ImageIOUtil)] (jinit_0 o) o))

    
(defn jm_read_1 [p_file]
  (let [this nil l_file (volatile! p_file)]
        (javax.imageio.ImageIO/read (JR/scall 'AbFileNativeUtil :jm_get_1 @l_file))))

    
(defn jm_write_3 [p_renderedImage p_name p_file]
  (let [this nil l_renderedImage (volatile! p_renderedImage) l_name (volatile! p_name) l_file (volatile! p_file)]
        (javax.imageio.ImageIO/write @l_renderedImage @l_name (JR/scall 'AbFileNativeUtil :jm_get_1 @l_file))))



