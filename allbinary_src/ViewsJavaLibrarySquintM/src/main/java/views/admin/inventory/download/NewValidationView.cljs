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
;; package views.admin.inventory.download

(ns NewValidationView (:require-macros [JR]))

(JR/register 'NewValidationView 'DownloadableInventoryItemView '[ValidationComponentInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (DownloadableInventoryItemView/jinit_2 this @l_transformInfoInterface (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)) (jinitfields this)
        (JR/fset this :itemInterface (BasicItem/jnew_0))
        (JR/fset this :downloadableItem (DownloadableItem/jnew_1 (JR/invoke (JR/fget this :itemInterface) :jm_getId_0))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'NewValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'NewValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_validationInfo_0 [this]
  (let []
        "Error Creating New Downloadable Item"))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'DownloadableInventoryItemView this :jm_getTransformInfoInterface_0)))



