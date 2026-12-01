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
;; package org.allbinary.servlet.file

(ns DownloadFileServlet (:require-macros [JR]))

(JR/register 'DownloadFileServlet 'javax.servlet.http.HttpServlet '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :DOWNLOAD nil)
  (JR/fdefault this :DEFAULT_BUFFER_SIZE 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :DOWNLOAD "download")
    (JR/fset this :DEFAULT_BUFFER_SIZE 16384)
  this)

(defn jinit_0 [this]
  (JR/jsuper-init this 'javax.servlet.http.HttpServlet [])
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'DownloadFileServlet)] (jinit_0 o) o))

    
(defn jm_processRequest_2 [this p_request p_response]
  (let [ l_request (volatile! p_request) l_response (volatile! p_response) l_inputStream (volatile! nil) l_requestPath (volatile! nil) l_beginIndex (volatile! nil) l_filePath (volatile! nil) l_file (volatile! nil) l_hashMap (volatile! nil) l_authenticationHelper (volatile! nil) l_contentType (volatile! nil) l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_inputStream nil)
        (try (do
            (JR/invoke (JR/scall 'BlisketServletUtil :jm_getInstance_0) :jm_init_1 @l_request)
            (vreset! l_requestPath (JR/invoke @l_request :jm_getRequestURI_0))
            (if (nil? @l_requestPath)
                (do
                (JR/invoke @l_response :jm_sendError_1 javax.servlet.http.HttpServletResponse/SC_NOT_FOUND)
                (JR/jreturn)))
            (vreset! l_beginIndex (JR/invoke @l_requestPath :jm_indexOf_1 (JR/fget this :DOWNLOAD)))
            (vreset! l_filePath (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (if (>= @l_beginIndex 0)
                (do
                (vreset! l_filePath (JR/invoke @l_requestPath :jm_substring_1 (int (JR/unchecked-add @l_beginIndex (JR/slength (JR/fget this :DOWNLOAD)))))))
                (do
                (JR/invoke @l_response :jm_sendError_1 javax.servlet.http.HttpServletResponse/SC_NOT_FOUND)))
            (vreset! l_file (JR/scall 'AbFile :jm_createAbFile_1 (str (JR/s (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) (JR/s @l_filePath))))
            (if (not (JR/invoke @l_file :jm_exists_0))
                (do
                (JR/invoke @l_response :jm_sendError_1 javax.servlet.http.HttpServletResponse/SC_NOT_FOUND)
                (JR/jreturn)))
            (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (vreset! l_authenticationHelper (JR/invoke (AuthenticationHelperFactory/jnew_0) :jm_getInstance_2 @l_hashMap @l_request))
            (if (JR/invoke @l_authenticationHelper :jm_isAuthenticated_0)
                (do
                (if (JR/invoke (JR/scall 'AuthenticationHelperUtil :jm_getInstance_0) :jm_isAuthorized_2 @l_authenticationHelper @l_filePath)
                    (do
                    (vreset! l_inputStream (JR/invoke (JR/scall 'CloudStreamUtil :jm_getInstance_0) :jm_getFile_1 @l_file))
                    (vreset! l_contentType (JR/invoke (JR/invoke this :jm_getServletContext_0) :jm_getMimeType_1 (JR/invoke @l_file :jm_getName_0)))
                    (if (nil? @l_contentType)
                        (do
                        (vreset! l_contentType "application/octet-stream")))
                    (JR/invoke @l_response :jm_reset_0)
                    (JR/invoke @l_response :jm_setBufferSize_1 (JR/fget this :DEFAULT_BUFFER_SIZE))
                    (JR/invoke @l_response :jm_setContentType_1 @l_contentType)
                    (JR/invoke @l_response :jm_setHeader_2 "Content-Length" (JR/s (JR/invoke @l_file :jm_length_0)))
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "attachment; filename=\"")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_file :jm_getName_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :QUOTE))
                    (JR/invoke @l_response :jm_setHeader_2 "Content-Disposition" (JR/to-string-of @l_stringBuffer))
                    (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_get_3 @l_inputStream (JR/invoke @l_response :jm_getOutputStream_0) (JR/anew "BYTE" 1 16348)))
                    (do
                    (JR/invoke @l_response :jm_sendError_2 javax.servlet.http.HttpServletResponse/SC_UNAUTHORIZED "You are not Authorized"))))
                (do
                (JR/invoke @l_response :jm_sendError_2 javax.servlet.http.HttpServletResponse/SC_UNAUTHORIZED "Please Login"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "processRequest()" @l_e)))
            (JR/invoke @l_response :jm_sendError_1 javax.servlet.http.HttpServletResponse/SC_NOT_FOUND)) :else (throw jt))))
            (finally
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 (JR/invoke @l_response :jm_getOutputStream_0))
            (if (not (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_inputStream))
                (do
                nil)))))))
(JR/signature 'DownloadFileServlet :jm_processRequest_2 "Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;" 'jm_processRequest_2)

    
(defn jm_doGet_2 [this p_request p_response]
  (let [ l_request (volatile! p_request) l_response (volatile! p_response)]
        (JR/invoke this :jm_processRequest_2 @l_request @l_response)))
(JR/signature 'DownloadFileServlet :jm_doGet_2 "Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;" 'jm_doGet_2)

    
(defn jm_doPost_2 [this p_request p_response]
  (let [ l_request (volatile! p_request) l_response (volatile! p_response)]
        (JR/invoke this :jm_processRequest_2 @l_request @l_response)))
(JR/signature 'DownloadFileServlet :jm_doPost_2 "Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;" 'jm_doPost_2)

    
(defn jm_getServletInfo_0 [this]
  (let []
        "Serves Up Cloud Files"))



