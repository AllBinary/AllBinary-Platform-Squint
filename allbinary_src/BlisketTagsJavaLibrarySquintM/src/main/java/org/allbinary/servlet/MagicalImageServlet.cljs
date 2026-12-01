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
;; package org.allbinary.servlet

(ns MagicalImageServlet (:require-macros [JR]))

(JR/register 'MagicalImageServlet 'javax.servlet.http.HttpServlet '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  (JR/jsuper-init this 'javax.servlet.http.HttpServlet [])
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'MagicalImageServlet)] (jinit_0 o) o))

    
(defn jm_processRequest_2 [this p_request p_response]
  (let [ l_request (volatile! p_request) l_response (volatile! p_response) l_inputStream (volatile! nil) l_requestURI (volatile! nil) l_file (volatile! nil) l_outputStream (volatile! nil) l_byteArray (volatile! nil) l_e (volatile! nil)]
        (vreset! l_inputStream nil)
        (try (do
            (JR/invoke (JR/scall 'BlisketServletUtil :jm_getInstance_0) :jm_init_1 @l_request)
            (vreset! l_requestURI (JR/invoke @l_request :jm_getRequestURI_0))
            (vreset! l_file (JR/scall 'AbFile :jm_createAbFile_1 (str (JR/s (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) (JR/s @l_requestURI))))
            (vreset! l_inputStream (JR/invoke (JR/scall 'CloudStreamUtil :jm_getInstance_0) :jm_getFileAnyWhere_1 @l_file))
            (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream 8000))
            (vreset! l_byteArray (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_getByteArray_3 @l_inputStream @l_outputStream (JR/anew "BYTE" 1 16384)))
            (JR/invoke @l_response :jm_setContentType_1 "image/jpeg;charset=utf-8")
            (JR/invoke (JR/invoke @l_response :jm_getOutputStream_0) :jm_write_1 @l_byteArray))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "processRequest()" @l_e)))) :else (throw jt))))
            (finally
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 (JR/invoke @l_response :jm_getOutputStream_0))
            (if (not (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_inputStream))
                (do
                (JR/invoke @l_response :jm_sendError_1 javax.servlet.http.HttpServletResponse/SC_NOT_FOUND)))))))
(JR/signature 'MagicalImageServlet :jm_processRequest_2 "Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;" 'jm_processRequest_2)

    
(defn jm_doGet_2 [this p_request p_response]
  (let [ l_request (volatile! p_request) l_response (volatile! p_response)]
        (JR/invoke this :jm_processRequest_2 @l_request @l_response)))
(JR/signature 'MagicalImageServlet :jm_doGet_2 "Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;" 'jm_doGet_2)

    
(defn jm_doPost_2 [this p_request p_response]
  (let [ l_request (volatile! p_request) l_response (volatile! p_response)]
        (JR/invoke this :jm_processRequest_2 @l_request @l_response)))
(JR/signature 'MagicalImageServlet :jm_doPost_2 "Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;" 'jm_doPost_2)

    
(defn jm_getServletInfo_0 [this]
  (let []
        "Serves Up Image From Local or Cloud"))



