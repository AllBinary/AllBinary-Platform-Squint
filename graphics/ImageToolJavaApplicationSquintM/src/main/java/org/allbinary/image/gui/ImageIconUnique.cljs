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
;; package org.allbinary.image.gui

(ns ImageIconUnique (:require-macros [JR]))

(JR/register 'ImageIconUnique 'javax.swing.ImageIcon '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :id 0)
  this)

    
(defn jinit_2 [this p_bufferedImage p_index]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_index (volatile! p_index)]
        (JR/jsuper-init this 'javax.swing.ImageIcon [@l_bufferedImage]) (jinitfields this)
        (JR/invoke this :jm_setId_1 @l_index))
  this)

(defn jnew_2 [p_bufferedImage p_index ]
  (let [o (JR/alloc 'ImageIconUnique)] (jinit_2 o p_bufferedImage p_index) o))

    
(defn jm_getId_0 [this]
  (let []
        (JR/fget this :id)))

    
(defn jm_setId_1 [this p_id]
  (let [ l_id (volatile! p_id)]
        (JR/fset this :id @l_id)))
(JR/signature 'ImageIconUnique :jm_setId_1 "I" 'jm_setId_1)



