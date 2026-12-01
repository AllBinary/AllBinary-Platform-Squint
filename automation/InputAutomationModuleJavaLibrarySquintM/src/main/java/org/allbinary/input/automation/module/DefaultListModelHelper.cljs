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
;; package org.allbinary.input.automation.module

(ns DefaultListModelHelper (:require-macros [JR]))

(JR/register 'DefaultListModelHelper nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :defaultListModel nil)
  (JR/fdefault this :vector nil)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :vector (BasicArrayListD/jnew_0))
        (JR/fset this :defaultListModel (JR/jvm-new javax.swing.DefaultListModel)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'DefaultListModelHelper)] (jinit_0 o) o))

    
(defn jm_initDefaultModelList_0 [this]
  (let [ l_size (volatile! nil) l_moduleName (volatile! nil) l_index (volatile! nil)]
        (JR/fset this :defaultListModel (JR/jvm-new javax.swing.DefaultListModel))
        (vreset! l_size (JR/invoke (JR/fget this :vector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_moduleName (JR/invoke (JR/fget this :vector) :jm_get_1 @l_index))
            (JR/invoke (JR/fget this :defaultListModel) :jm_addElement_1 @l_moduleName)))))

    
(defn jm_getListModel_0 [this]
  (let []
        (JR/fget this :defaultListModel)))

    
(defn jm_add_1 [this p_string]
  (let [ l_string (volatile! p_string)]
        (JR/invoke (JR/fget this :vector) :jm_add_1 @l_string)))
(JR/signature 'DefaultListModelHelper :jm_add_1 "Ljava/lang/String;" 'jm_add_1)

    
(defn jm_remove_1 [this p_string]
  (let [ l_string (volatile! p_string)]
        (JR/invoke (JR/fget this :vector) :jm_remove_1 @l_string)))
(JR/signature 'DefaultListModelHelper :jm_remove_1 "Ljava/lang/String;" 'jm_remove_1)



