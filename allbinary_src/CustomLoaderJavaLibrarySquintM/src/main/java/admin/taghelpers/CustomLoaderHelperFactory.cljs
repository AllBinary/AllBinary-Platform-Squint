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
;; package admin.taghelpers

(ns CustomLoaderHelperFactory (:require-macros [JR]))

(JR/register 'CustomLoaderHelperFactory nil '[TagHelperFactoryInterface])

(def jsv_CLASSNAME (atom nil))
(def jsv_FACTORYNAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASSNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASSNAME)
(defn jstatic_set_CLASSNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASSNAME v))
(defn jstatic_FACTORYNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_FACTORYNAME)
(defn jstatic_set_FACTORYNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FACTORYNAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASSNAME "admin.taghelpers.CustomLoaderHelper")
    (reset! jsv_FACTORYNAME "CustomLoaderHelperFactory")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'CustomLoaderHelperFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext) l_abeClientInformation (volatile! nil)]
        (vreset! l_abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
        (JR/scall 'HelperFactory :jm_getInstance_5 @l_abeClientInformation (CustomLoaderHelperFactory/jstatic_FACTORYNAME) (CustomLoaderHelperFactory/jstatic_CLASSNAME) @l_hashMap @l_pageContext)))
(JR/signature 'CustomLoaderHelperFactory :jm_getInstance_2 "Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" 'jm_getInstance_2)

    
(defn jm_getInstance_1 [this p_abeClientInformation]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation)]
        (JR/scall 'HelperFactory :jm_getInstance_3 @l_abeClientInformation (CustomLoaderHelperFactory/jstatic_FACTORYNAME) (CustomLoaderHelperFactory/jstatic_CLASSNAME))))
(JR/signature 'CustomLoaderHelperFactory :jm_getInstance_1 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;" 'jm_getInstance_1)



