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
;; package org.allbinary.media.image.filter

;;TWB - replace with file visitor version
(ns ImageFileFilter (:require-macros [JR]))

(JR/register 'ImageFileFilter 'javax.swing.filechooser.FileFilter '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (JR/jsuper-init this 'javax.swing.filechooser.FileFilter [])
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ImageFileFilter)] (jinit_0 o) o))

    
(defn jm_accept_1 [this p_f]
  (let [ l_f (volatile! p_f) l_s (volatile! nil) l_i (volatile! nil) l_ext (volatile! nil)](JR/method
        (if (JR/invoke @l_f :jm_isDirectory_0)
            (do
            (JR/jreturn true)))
        (vreset! l_s (JR/invoke @l_f :jm_getName_0))
        (vreset! l_i (JR/invoke @l_s :jm_lastIndexOf_1 \.))
        (if (and (> @l_i 0) (< @l_i (int (JR/unchecked-subtract (JR/slength @l_s) 1))))
            (do
            (vreset! l_ext (JR/invoke (JR/invoke @l_s :jm_substring_1 (int (JR/unchecked-add @l_i 1))) :jm_toLowerCase_0))
            (if (or (JR/sequals @l_ext "jpg") (JR/sequals @l_ext "jpeg"))
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'ImageFileFilter :jm_accept_1 "Ljava/io/File;" 'jm_accept_1)

    
(defn jm_getDescription_0 [this]
  (let []
        "Accepts .jpg and .jpeg files"))



