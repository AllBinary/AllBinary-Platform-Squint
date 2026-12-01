;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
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
;; package org.allbinary.game.layer.geological.resources

(ns GeologicalResource (:require-macros [JR]))

(JR/register 'GeologicalResource nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :total 0)
  (JR/fdefault this :initTotal 0)
  this)

    
(defn jinit_1 [this p_initTotal]
  (let [ l_initTotal (volatile! p_initTotal)]
    nil (jinitfields this)
        (JR/fset this :initTotal @l_initTotal)
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_1 [p_initTotal ]
  (let [o (JR/alloc 'GeologicalResource)] (jinit_1 o p_initTotal) o))

    
(defn jm_init_0 [this]
  (let []
        (JR/invoke this :jm_setTotal_1 (JR/fget this :initTotal))))

    
(defn jm_add_1 [this p_value]
  (let [ l_value (volatile! p_value) l_max (volatile! nil)]
        (vreset! l_max java.lang.Integer/MAX_VALUE)
        (if (> (int (JR/unchecked-add (JR/invoke this :jm_getTotal_0) @l_value)) @l_max)
            (do
            (JR/invoke this :jm_setTotal_1 @l_max))
            (do
            (JR/invoke this :jm_setTotal_1 (int (JR/unchecked-add (JR/invoke this :jm_getTotal_0) @l_value)))))))
(JR/signature 'GeologicalResource :jm_add_1 "I" 'jm_add_1)

    
(defn jm_remove_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (if (< (int (JR/unchecked-subtract (JR/invoke this :jm_getTotal_0) @l_value)) 0)
            (do
            (JR/invoke this :jm_setTotal_1 0))
            (do
            (JR/invoke this :jm_setTotal_1 (int (JR/unchecked-subtract (JR/invoke this :jm_getTotal_0) @l_value)))))))
(JR/signature 'GeologicalResource :jm_remove_1 "I" 'jm_remove_1)

    
(defn jm_getTotal_0 [this]
  (let []
        (JR/fget this :total)))

    
(defn jm_setTotal_1 [this p_total]
  (let [ l_total (volatile! p_total)]
        (JR/fset this :total @l_total)))
(JR/signature 'GeologicalResource :jm_setTotal_1 "I" 'jm_setTotal_1)



