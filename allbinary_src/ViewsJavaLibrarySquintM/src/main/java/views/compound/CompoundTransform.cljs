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
;; package views.compound

(ns CompoundTransform (:require-macros [JR]))

(JR/register 'CompoundTransform 'AbTransformer '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :abeClientInformation nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_objectConfig (volatile! nil) l_templateInputStream (volatile! nil)]
        (AbTransformer/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/invoke this :jm_setURIResolver_1 (StoreUriResolver/jnew_2 (JR/invoke this :jm_getTransformInfoInterface_0) (JR/invoke this :jm_getURIResolver_0)))
        (vreset! l_objectConfig (CompoundContextTransformInfoObjectConfig/jnew_3 (JR/fget this :abeClientInformation) (JR/invoke this :jm_getTransformInfoInterface_0) (JR/invoke (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getObjectConfigInterface_0) :jm_toXmlDoc_0)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "\nObjectConfig: \n") (JR/s (JR/to-string-of @l_objectConfig))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (vreset! l_templateInputStream (JR/invoke @l_objectConfig :jm_createInputStream_0))
        (JR/invoke this :jm_setInputStream_1 @l_templateInputStream))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'CompoundTransform)] (jinit_1 o p_transformInfoInterface) o))



