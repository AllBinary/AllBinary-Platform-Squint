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
;; package taghelpers

(ns ViewHelper (:require-macros [JR]))

(JR/register 'ViewHelper nil '[TransformInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :componentInterface nil)
  (JR/fdefault this :NO_TYPE 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
    (JR/fset this :NO_TYPE 0)
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
    nil (jinitfields this)
        (JR/fset this :componentInterface (JR/invoke (JR/scall 'TransformFactory :jm_getInstance_0) :jm_getInstance_3 (JR/fget this :abeClientInformation) @l_hashMap @l_pageContext)))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'ViewHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_getTypeId_0 [this]
  (let []
        (JR/fget this :NO_TYPE)))

    
(defn jm_view_0 [this]
  (let [ l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (JR/invoke (JR/fget this :componentInterface) :jm_view_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to View: ")
            (if (some? (JR/fget this :componentInterface))
                (do
                (vreset! l_error (str (JR/s @l_error) (JR/s (JR/class-name (JR/fget this :componentInterface))))))
                (do
                (vreset! l_error (str (JR/s @l_error) (JR/s "Unknown")))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_toXmlDoc_0 [this]
  (let [ l_error (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Hmm: ") (JR/s (JR/invoke (JR/invoke (JR/fget this :componentInterface) :jm_getTransformDocumentInterface_0) :jm_getDoc_0))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to View: ")
            (if (some? (JR/fget this :componentInterface))
                (do
                (vreset! l_error (str (JR/s @l_error) (JR/s (JR/class-name (JR/fget this :componentInterface))))))
                (do
                (vreset! l_error (str (JR/s @l_error) (JR/s "Unknown")))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt)))))))

    
(defn jm_getViewObject_0 [this]
  (let []
        (JR/fget this :componentInterface)))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke (JR/fget this :componentInterface) :jm_getTransformInfoInterface_0)))

    
(defn jm_getTransformDocumentInterface_0 [this]
  (let []
        nil))

    
(defn jm_setTransformDocumentInterface_1 [this p_viewDocumentInterface]
  (let [ l_viewDocumentInterface (volatile! p_viewDocumentInterface)]
        nil))
(JR/signature 'ViewHelper :jm_setTransformDocumentInterface_1 "Lorg/allbinary/logic/visual/transform/data/TransformDocumentInterface;" 'jm_setTransformDocumentInterface_1)



